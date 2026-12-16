import csv, json, glob, re, os, statistics as st, collections, datetime
import xml.etree.ElementTree as ET
from scipy.stats import wilcoxon

H = 'hasil'
P = ['petclinic_run1', 'petclinic_run2', 'petclinic_run3']
A = ['algo_run1', 'algo_run2', 'algo_run3']
out = {}

def jac(d):
    per = {}
    for r in csv.DictReader(open(f'{H}/{d}/jacoco.csv')):
        k = r['PACKAGE'] + '.' + r['CLASS']
        per[k] = {x: int(r[x]) for x in ('LINE_MISSED', 'LINE_COVERED', 'BRANCH_MISSED', 'BRANCH_COVERED')}
        per[k]['pkg'] = r['PACKAGE']
    return per

def mut(d):
    per = collections.defaultdict(collections.Counter)
    for m in ET.parse(f'{H}/{d}/mutations.xml').getroot().iter('mutation'):
        c = m.findtext('mutatedClass').replace('$', '.')
        per[c][m.get('status')] += 1
    return per

def tot(d):
    m = mut(d); rows = list(csv.DictReader(open(f'{H}/{d}/jacoco.csv')))
    lm = sum(int(r['LINE_MISSED']) for r in rows); lc = sum(int(r['LINE_COVERED']) for r in rows)
    bm = sum(int(r['BRANCH_MISSED']) for r in rows); bc = sum(int(r['BRANCH_COVERED']) for r in rows)
    c = collections.Counter()
    for v in m.values(): c.update(v)
    k = c['KILLED'] + c['TIMED_OUT']; n = sum(c.values())
    return dict(line=100*lc/(lc+lm), branch=100*bc/(bc+bm), lines=lc+lm, branches=bc+bm,
                mutants=n, killed=c['KILLED'], timed_out=c['TIMED_OUT'], survived=c['SURVIVED'], no_coverage=c['NO_COVERAGE'],
                ms=100*k/n, ts=100*k/(k+c['SURVIVED']))

out['total'] = {d: tot(d) for d in ['petclinic_bawaan', 'petclinic_lama'] + P + ['algo_bawaan', 'algo_lama'] + A}

def pct(cov, miss):
    return None if cov + miss == 0 else 100 * cov / (cov + miss)

# ---------- Wilcoxon per kelas (Algorithms) ----------
def perclass(runs, base):
    jb = jac(base); jr = [jac(r) for r in runs]
    mb = mut(base); mr = [mut(r) for r in runs]
    res = {}
    for metric in ('line', 'branch', 'ms'):
        pairs = []
        if metric in ('line', 'branch'):
            M, C = ('LINE_MISSED', 'LINE_COVERED') if metric == 'line' else ('BRANCH_MISSED', 'BRANCH_COVERED')
            for k, v in jb.items():
                b = pct(v[C], v[M])
                if b is None: continue
                cs = [pct(j[k][C], j[k][M]) for j in jr if k in j]
                if len(cs) != len(runs): continue
                pairs.append((k, b, st.median(cs)))
        else:
            for k, v in mb.items():
                n = sum(v.values())
                if n == 0: continue
                b = 100 * (v['KILLED'] + v['TIMED_OUT']) / n
                cs = []
                for m in mr:
                    if k in m and sum(m[k].values()) > 0:
                        cs.append(100 * (m[k]['KILLED'] + m[k]['TIMED_OUT']) / sum(m[k].values()))
                if len(cs) != len(runs): continue
                pairs.append((k, b, st.median(cs)))
        diffs = [c - b for _, b, c in pairs]
        nz = [x for x in diffs if abs(x) > 1e-9]
        w = wilcoxon([c for _, b, c in pairs], [b for _, b, c in pairs], zero_method='wilcox')
        wp = wilcoxon([c for _, b, c in pairs], [b for _, b, c in pairs], zero_method='pratt')
        res[metric] = dict(classes=len(pairs), n_nonzero=len(nz), copilot_higher=sum(x > 0 for x in nz),
                           copilot_lower=sum(x < 0 for x in nz), ties=len(pairs)-len(nz),
                           median_base=st.median(b for _, b, c in pairs), median_copilot=st.median(c for _, b, c in pairs),
                           W=float(w.statistic), p=float(w.pvalue), p_pratt=float(wp.pvalue),
                           zero_base=sum(1 for _, b, c in pairs if b == 0), zero_copilot=sum(1 for _, b, c in pairs if c == 0),
                           biggest_gain=sorted(((round(c-b,1), k) for k, b, c in pairs), reverse=True)[:8],
                           biggest_loss=sorted(((round(c-b,1), k) for k, b, c in pairs))[:8])
    return res

out['wilcoxon_algo'] = perclass(A, 'algo_bawaan')
out['wilcoxon_algo_lama'] = perclass(['algo_lama'], 'algo_bawaan')

# ---------- per package ----------
def perpkg(runs, base, prefix):
    def agg(d):
        j = jac(d); m = mut(d); r = collections.defaultdict(collections.Counter)
        for k, v in j.items():
            p = v['pkg'].replace(prefix, '') or '(root)'
            for x in ('LINE_MISSED', 'LINE_COVERED', 'BRANCH_MISSED', 'BRANCH_COVERED'): r[p][x] += v[x]
        for k, v in m.items():
            p = k.rsplit('.', 1)[0]
            # nested classes: strip until a package known
            while p and p.replace(prefix, '') not in r and '.' in p: p = p.rsplit('.', 1)[0]
            p = p.replace(prefix, '') or '(root)'
            r[p]['mk'] += v['KILLED'] + v['TIMED_OUT']; r[p]['mn'] += sum(v.values())
        o = {}
        for p, c in r.items():
            o[p] = dict(line=pct(c['LINE_COVERED'], c['LINE_MISSED']), branch=pct(c['BRANCH_COVERED'], c['BRANCH_MISSED']),
                        ms=(100*c['mk']/c['mn'] if c['mn'] else None), lines=c['LINE_COVERED']+c['LINE_MISSED'])
        return o
    b = agg(base); rs = [agg(r) for r in runs]
    o = {}
    for p in sorted(b):
        def med(key):
            xs = [r[p][key] for r in rs if p in r and r[p][key] is not None]
            return st.median(xs) if xs else None
        o[p] = dict(lines=b[p]['lines'], base_line=b[p]['line'], cop_line=med('line'), base_branch=b[p]['branch'],
                    cop_branch=med('branch'), base_ms=b[p]['ms'], cop_ms=med('ms'))
    return o

out['pkg_petclinic'] = perpkg(P, 'petclinic_bawaan', 'org.springframework.samples.petclinic.')
out['pkg_algo'] = perpkg(A, 'algo_bawaan', 'com.thealgorithms.')

# ---------- metrik statis kode test ----------
ANN = re.compile(r'@(Test|ParameterizedTest|RepeatedTest|TestFactory|TestTemplate)\b')
ASSERT = re.compile(r'\b(assert\w*|assertThat\w*|verify\w*|fail)\s*\(|\.andExpect\s*\(')
NEG = re.compile(r'assertThrows|assertThatThrownBy|assertThatExceptionOfType|assertThatCode|isInstanceOf\(\s*\w*Exception|Exception\.class|status\(\)\.is4|isNotFound\(\)|isBadRequest\(\)|isUnauthorized\(\)|isForbidden\(\)|isConflict\(\)|isUnprocessable|isMethodNotAllowed')
SB = re.compile(r'@(?:[\w.]+\.)?Tag\(\s*"suspected-bug"\s*\)')

def strip_comments(s):
    s = re.sub(r'/\*.*?\*/', '', s, flags=re.S)
    return re.sub(r'//[^\n]*', '', s)

def methods(src):
    s = strip_comments(src); res = []
    for m in ANN.finditer(s):
        i = s.find('{', m.end())
        if i < 0: continue
        depth = 0; j = i
        while j < len(s):
            ch = s[j]
            if ch == '"':
                j += 1
                while j < len(s) and s[j] != '"':
                    if s[j] == '\\': j += 1
                    j += 1
            elif ch == '{': depth += 1
            elif ch == '}':
                depth -= 1
                if depth == 0: break
            j += 1
        header = s[m.start():i]; body = s[i:j+1]
        res.append(dict(kind=m.group(1), header=header, body=body, lines=body.count('\n')+1,
                        sb=bool(SB.search(header) or SB.search(s[max(0, m.start()-300):m.start()]))))
    return res

def static(d):
    files = [f for f in glob.glob(f'{H}/{d}/src-test/**/*.java', recursive=True) if '/src-test/test/' not in f]
    ms = []; sb_class_tags = 0
    for f in files:
        src = open(f, encoding='utf-8', errors='ignore').read()
        ms += methods(src)
    n = len(ms)
    asserts = [len(ASSERT.findall(x['body'])) for x in ms]
    sbm = [x for x in ms if x['sb']]
    return dict(files=len(files), test_methods=n, assert_per_method=sum(asserts)/n, lines_per_method=sum(x['lines'] for x in ms)/n,
                parameterized_pct=100*sum(x['kind'] == 'ParameterizedTest' for x in ms)/n,
                negative_pct=100*sum(bool(NEG.search(x['body'])) for x in ms)/n,
                zero_assert=sum(a == 0 for a in asserts), suspected_bug_methods=len(sbm),
                suspected_bug_tag_occurrences=sum(len(SB.findall(open(f, encoding='utf-8', errors='ignore').read())) for f in files))

out['static'] = {d: static(d) for d in ['petclinic_bawaan', 'petclinic_lama'] + P + ['algo_bawaan', 'algo_lama'] + A}

# surefire test counts
def sf(d):
    c = collections.Counter()
    for f in glob.glob(f'{H}/{d}/surefire/TEST-*.xml'):
        r = ET.parse(f).getroot()
        for k in ('tests', 'failures', 'errors', 'skipped'): c[k] += int(r.get(k, 0))
    return dict(c)
out['surefire'] = {d: sf(d) for d in out['static']}

# suspected-bug: kelas yang ditandai, konsistensi antar-run
def sb_classes(d):
    cls = set()
    for f in glob.glob(f'{H}/{d}/src-test/**/*.java', recursive=True):
        if '/src-test/test/' in f: continue
        if SB.search(open(f, encoding='utf-8', errors='ignore').read()): cls.add(os.path.basename(f)[:-5])
    return cls
out['sb_overlap'] = {}
for proj, runs in (('petclinic', P), ('algo', A)):
    sets = [sb_classes(r) for r in runs]
    out['sb_overlap'][proj] = dict(per_run=[len(s) for s in sets], all3=sorted(set.intersection(*sets)),
                                   union=len(set.union(*sets)), atleast2=len([c for c in set.union(*sets) if sum(c in s for s in sets) >= 2]))

# ---------- usaha pembangkitan dari chat ----------
def chat(d):
    rq = json.load(open(f'chat/{d}/chat.json', encoding='utf-8'))['requests']
    r = rq[0]
    resp = [x for q in rq for x in q['response']]
    ti = [x for x in resp if x.get('kind') == 'toolInvocationSerialized']
    cmds = [x['toolSpecificData']['commandLine']['original'] for x in ti if isinstance(x.get('toolSpecificData'), dict) and x['toolSpecificData'].get('kind') == 'terminal']
    mvn = [c for c in cmds if re.search(r'\bmvn(\.cmd)?\b', c)]
    pit = [c for c in mvn if 'mutationCoverage' in c or 'pitest' in c]
    mt = collections.Counter()
    for q in rq:
        for m in (q.get('modelTotals') or []):
            mt['in'] += m['inputTokens']; mt['cached'] += m['cachedTokens']; mt['out'] += m['outputTokens']
    start = rq[0]['timestamp']; end = max(q.get('modelState', {}).get('completedAt') or 0 for q in rq)
    return dict(requests=len(rq), models=sorted({m['model'] for q in rq for m in (q.get('modelTotals') or [])}),
                minutes=(end-start)/60000, credits=sum(q.get('copilotCredits') or 0 for q in rq),
                input_tokens=mt['in'], cached_tokens=mt['cached'], output_tokens=mt['out'],
                tool_calls=len(ti), terminal_cmds=len(cmds), mvn_cmds=len(mvn), pit_cmds=len(pit),
                edits=sum(1 for x in resp if x.get('kind') == 'externalEdit'),
                subagents=sum(1 for x in ti if x.get('toolId') == 'task'),
                start=str(datetime.datetime.fromtimestamp(start/1000, datetime.timezone.utc).replace(tzinfo=None)+datetime.timedelta(hours=7)))
out['effort'] = {d: chat(d) for d in P + A}

json.dump(out, open('hasil_analisis.json', 'w'), indent=1, default=str)
print(json.dumps(out, indent=1, default=str)[:200])
