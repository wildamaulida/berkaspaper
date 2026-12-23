"""Junior developer vs Copilot, per proyek mahasiswa.

Jalankan dari folder eksperimen-revisi setelah semua label selesai diukur:
    python _analisis\\analisis_mahasiswa.py kidney
    python _analisis\\analisis_mahasiswa.py praventa
Label yang dibaca: hasil/<proyek>_junior dan hasil/<proyek>_run1..3
(label lain bisa diberikan: python ... <nama> <label_manual> <run1> <run2> <run3>)
Keluaran: _analisis/<nama>_total.csv, _kelas.csv, _mutan.csv, _wilcoxon.csv
"""
import collections, csv, glob, re, statistics as st, sys
import xml.etree.ElementTree as ET
try:
    from scipy.stats import wilcoxon
except ImportError:
    wilcoxon = None

nama = sys.argv[1]
manual, runs = (sys.argv[2], sys.argv[3:]) if len(sys.argv) > 2 else (f'{nama}_junior', [f'{nama}_run{i}' for i in (1, 2, 3)])
semua = [manual] + runs
JENIS = ('METHOD', 'LINE', 'BRANCH')

def pct(a, b):
    return 100 * a / b if b else None

def jacoco(d):
    out = {}
    for r in csv.DictReader(open(f'hasil/{d}/jacoco.csv', encoding='utf-8')):
        v = {j: (int(r[j + '_COVERED']), int(r[j + '_COVERED']) + int(r[j + '_MISSED'])) for j in JENIS}
        v['CLASS'] = (int(int(r['INSTRUCTION_COVERED']) > 0), 1)
        v['INSTR_MISSED'] = int(r['INSTRUCTION_MISSED']); v['BRANCH_MISSED'] = int(r['BRANCH_MISSED'])
        out[r['PACKAGE'] + '.' + r['CLASS']] = v
    return out

def pit(d):
    """kunci mutan -> status. Kunci memakai lokasi bytecode, jadi mutan yang sama punya kunci sama di semua sumber."""
    out = {}; dobel = collections.Counter()
    for m in ET.parse(f'hasil/{d}/mutations.xml').getroot().iter('mutation'):
        t = lambda x: (m.findtext(x) or '').strip()
        idx = ','.join(e.text for e in m.iter('index')); blk = ','.join(e.text for e in m.iter('block'))
        k = (t('mutatedClass').replace('$', '.'), t('mutatedMethod'), t('methodDescription'), t('lineNumber'), t('mutator').split('.')[-1], idx, blk, t('description'))
        dobel[k] += 1
        out[k + (dobel[k],)] = m.get('status')
    return out

MATI = ('KILLED', 'TIMED_OUT')
ANN = re.compile(r'@(Test|ParameterizedTest|RepeatedTest|TestFactory|TestTemplate)\b')
ASSERT = re.compile(r'\b(assert\w*|verify\w*|fail)\s*\(|\.andExpect\s*\(')
NEG = re.compile(r'assertThrows|assertThatThrownBy|assertThatExceptionOfType|assertThatCode|isInstanceOf\(\s*\w*Exception|Exception\.class|status\(\)\.is4|isNotFound\(\)|isBadRequest\(\)|isUnauthorized\(\)|isForbidden\(\)|isConflict\(\)|isUnprocessable|isMethodNotAllowed')
SB = re.compile(r'@(?:[\w.]+\.)?Tag\(\s*"suspected-bug"\s*\)')

def statis(d):  # pola sama dengan analisis.py yang dipakai di artikel
    ms = []; sb = 0
    for f in glob.glob(f'hasil/{d}/src-test/**/*.java', recursive=True):
        s = open(f, encoding='utf-8', errors='ignore').read()
        s = re.sub(r'//[^\n]*', '', re.sub(r'/\*.*?\*/', '', s, flags=re.S)); sb += len(SB.findall(s))
        for m in ANN.finditer(s):
            i = s.find('{', m.end())
            if i < 0: continue
            depth, j = 0, i
            while j < len(s):
                if s.startswith('"""', j):
                    e = s.find('"""', j + 3); j = e + 2 if e > 0 else len(s)
                elif s[j] == '"':
                    j += 1
                    while j < len(s) and s[j] != '"': j += 2 if s[j] == '\\' else 1
                elif s[j] == '{': depth += 1
                elif s[j] == '}':
                    depth -= 1
                    if not depth: break
                j += 1
            ms.append((m.group(1), s[i:j + 1]))
    n = len(ms) or 1; a = [len(ASSERT.findall(b)) for _, b in ms]
    return {'method_test': len(ms), 'assertion_per_method': sum(a) / n, 'baris_per_method': sum(b.count('\n') + 1 for _, b in ms) / n,
            'berparameter_%': 100 * sum(k == 'ParameterizedTest' for k, _ in ms) / n, 'jalur_negatif_%': 100 * sum(bool(NEG.search(b)) for _, b in ms) / n,
            'tanpa_assertion': sum(x == 0 for x in a), 'tag_suspected_bug': sb}

def surefire(d):
    c = collections.Counter()
    for f in glob.glob(f'hasil/{d}/surefire/TEST-*.xml'):
        r = ET.parse(f).getroot()
        for k in ('tests', 'failures', 'errors', 'skipped'): c[k] += int(r.get(k, 0))
    return {'test_dijalankan': c['tests'], 'test_gagal': c['failures'] + c['errors'], 'test_skip': c['skipped']}

J = {d: jacoco(d) for d in semua}; P = {d: pit(d) for d in semua}
LUAR=('LabResult','SessionManager')
J = {d:{k:v for k,v in x.items() if k.split('.')[-1] not in LUAR} for d,x in J.items()}
P = {d:{k:v for k,v in x.items() if k[0].split('.')[-1] not in LUAR} for d,x in P.items()}
_g=glob.glob
glob.glob=lambda *a,**k:[f for f in _g(*a,**k) if not re.search(r'(LabResult|SessionManager)Test\.(java|xml)$',f)]


# Semua sumber harus diukur pada kode produksi yang sama
for d in runs:
    a = {k: [v[j][1] for j in JENIS] for k, v in J[manual].items()}; b = {k: [v[j][1] for j in JENIS] for k, v in J[d].items()}
    if a != b: print(f'PERINGATAN: kelas/jumlah line {d} berbeda dari {manual}. Cek src/main dan mvn clean.')
    if set(P[manual]) != set(P[d]): print(f'PERINGATAN: himpunan mutan {d} berbeda dari {manual} ({len(set(P[manual]) ^ set(P[d]))} mutan). Tabel mutan hanya memakai irisannya.')

def total(d):
    o = {j.lower() + '_%': pct(sum(v[j][0] for v in J[d].values()), sum(v[j][1] for v in J[d].values())) for j in ('CLASS',) + JENIS}
    c = collections.Counter(P[d].values()); k = c['KILLED'] + c['TIMED_OUT']
    o.update({'mutation_score_%': pct(k, sum(c.values())), 'test_strength_%': pct(k, k + c['SURVIVED']), 'mutan': sum(c.values()), 'killed': c['KILLED'],
              'timed_out': c['TIMED_OUT'], 'survived': c['SURVIVED'], 'no_coverage': c['NO_COVERAGE'],
              'missed_instructions': sum(v['INSTR_MISSED'] for v in J[d].values()), 'missed_branches': sum(v['BRANCH_MISSED'] for v in J[d].values())})
    o.update(statis(d)); o.update(surefire(d)); return o

def tulis(nm, kepala, baris):
    with open(f'_analisis/{nama}_{nm}.csv', 'w', newline='', encoding='utf-8-sig') as f:
        w = csv.writer(f); w.writerow(kepala); w.writerows([['' if x is None else round(x, 1) if isinstance(x, float) and x > 0.1 or x == 0.0 else x for x in b] for b in baris])

T = {d: total(d) for d in semua}
tb = [[k, T[manual][k]] + [T[r][k] for r in runs] + [st.median(T[r][k] for r in runs), min(T[r][k] for r in runs), max(T[r][k] for r in runs)]
      for k in T[manual] if all(T[r][k] is not None for r in semua)]
tulis('total', ['metrik', manual] + runs + ['copilot_median', 'copilot_min', 'copilot_max'], tb)

# Per kelas: nilai Copilot = median tiga run
ms = {d: collections.defaultdict(lambda: [0, 0]) for d in semua}
for d in semua:
    for k, s in P[d].items(): ms[d][k[0]][0] += s in MATI; ms[d][k[0]][1] += 1
pasang = collections.defaultdict(list); kelas = []
for c in sorted(set(J[manual]) | set(ms[manual])):
    b = [c]
    for j in JENIS + ('MS',):
        f = (lambda d: pct(*ms[d][c]) if c in ms[d] else None) if j == 'MS' else (lambda d: pct(*J[d][c][j]) if c in J[d] else None)
        v = [f(d) for d in semua]
        if None in v: b += [None, None]; continue
        m = st.median(v[1:]); b += [v[0], m]; pasang[j].append((c, v[0], m))
    kelas.append(b)
tulis('kelas', ['kelas'] + [f'{j.lower()}_{s}' for j in JENIS + ('MS',) for s in ('manual', 'copilot')], kelas)

def p_eksak(d):
    """Wilcoxon signed-rank dua sisi, eksak (semua kombinasi tanda), untuk jumlah kelas berbeda yang kecil."""
    u = sorted(abs(round(x, 9)) for x in d); r = [st.mean(i + 1 for i, y in enumerate(u) if y == abs(round(x, 9))) for x in d]
    t = sum(r) / 2; amati = abs(sum(k for k, x in zip(r, d) if x > 0) - t); n = len(d)
    return sum(abs(sum(k for j, k in enumerate(r) if b >> j & 1) - t) >= amati - 1e-9 for b in range(2 ** n)) / 2 ** n

wb = []
for j, p in pasang.items():
    nz = [(m, c) for _, m, c in p if abs(c - m) > 1e-9]; n = len(nz)
    if n < 6: pv, ket = None, 'N < 6: Wilcoxon dua sisi tidak mungkin p < 0,05, laporkan deskriptif'
    elif n <= 16: pv, ket = p_eksak([c - m for m, c in nz]), 'p eksak'
    elif wilcoxon is None: pv, ket = None, 'scipy belum terpasang (pip install scipy)'
    else: pv, ket = float(wilcoxon([c for _, _, c in p], [m for _, m, _ in p], zero_method='wilcox').pvalue), ''
    wb.append([j.lower(), len(p), n, sum(c > m for m, c in nz), sum(c < m for m, c in nz), st.median(m for _, m, _ in p), st.median(c for _, _, c in p), '' if pv is None else f'{pv:.4g}', ket])
tulis('wilcoxon', ['metrik', 'kelas_dianalisis', 'kelas_berbeda_N', 'copilot_lebih_tinggi', 'copilot_lebih_rendah', 'median_manual', 'median_copilot', 'p', 'keterangan'], wb)

# Mutan yang sama, siapa yang membunuh. Copilot dianggap membunuh bila mati di >= separuh run (2 dari 3)
bersama = set.intersection(*(set(P[d]) for d in semua)); sel = collections.Counter(); mb = []
for k in sorted(bersama):
    h = [P[d][k] in MATI for d in semua]; ai = sum(h[1:]) * 2 >= len(runs)
    g = {(1, 1): 'keduanya', (1, 0): 'hanya manual', (0, 1): 'hanya copilot', (0, 0): 'tidak ada'}[int(h[0]), int(ai)]
    sel[g] += 1; mb.append([g, *k[:2], k[3], k[4], k[7]] + [P[d][k] for d in semua])
tulis('mutan', ['dibunuh_oleh', 'kelas', 'method', 'baris', 'mutator', 'deskripsi'] + semua, mb)

fm = lambda x: x if isinstance(x, str) else f'{x:.1f}'
print(f'\n== {nama}: total ({manual} | {" | ".join(runs)} | median) ==')
for b in tb: print(f'{b[0]:24}', *(fm(x) for x in b[1:-2]), sep='\t')
print('\n== Wilcoxon per kelas =='); [print(*b, sep='\t') for b in wb]
print('\n== Mutan dibunuh oleh =='); print(dict(sel))
