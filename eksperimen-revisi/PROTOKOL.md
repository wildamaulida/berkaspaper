# Protokol eksperimen ulang

Tujuan: 3 run Copilot per proyek (6 run total), semuanya diukur dengan pom dan versi alat yang sama. Test bawaan juga diukur ulang dengan pom yang sama.

Perkiraan waktu: sekitar 2 jam per run Copilot, ditambah 10–40 menit pengukuran per run (PIT petclinic paling lama).

## 0. Persiapan (sudah disiapkan Claude)

Semua sudah ada di `D:\wilda\Skripsiiii\Rencana Project yang akan digunakan\Claude\eksperimen-revisi`:

```
eksperimen-revisi\
  pom\      pom-petclinic.xml, pom-thealgorithms.xml (pom pengukuran)
  prompt\   prompt-v2.md (satu prompt, sama persis untuk semua run dan kedua proyek)
  run\
    petclinic_bawaan, algo_bawaan     <- salinan folder "Senior" (test bawaan)
    petclinic_lama, algo_lama         <- salinan folder "AI" (hasil Copilot lama)
    petclinic_run1..3, algo_run1..3   <- salinan "Senior" dengan src\test kosong dan pom pengukuran
  hasil\    diisi otomatis oleh ukur.ps1
  chat\     ekspor chat dan screenshot per run
  ukur.ps1, log-run.csv, PROTOKOL.md
```

Folder asli "Senior" dan "AI" tidak diubah.

Sebelum mulai, buka PowerShell di folder `eksperimen-revisi`, lalu cek `java -version` dan `mvn -v`. Maven minimal 3.9.9. Tutup VS Code selama pengukuran supaya ekstensi Java tidak ikut mengompilasi ke folder `target` (lihat catatan di bawah).

## 1. Ukur test bawaan dan data lama (sekali)

```
powershell -ExecutionPolicy Bypass -File .\ukur.ps1 -ProjectDir .\run\petclinic_bawaan -Label petclinic_bawaan -PomFile .\pom\pom-petclinic.xml
powershell -ExecutionPolicy Bypass -File .\ukur.ps1 -ProjectDir .\run\algo_bawaan -Label algo_bawaan -PomFile .\pom\pom-thealgorithms.xml
powershell -ExecutionPolicy Bypass -File .\ukur.ps1 -ProjectDir .\run\petclinic_lama -Label petclinic_lama -PomFile .\pom\pom-petclinic.xml
powershell -ExecutionPolicy Bypass -File .\ukur.ps1 -ProjectDir .\run\algo_lama -Label algo_lama -PomFile .\pom\pom-thealgorithms.xml
```

Kalau skrip berhenti dengan pesan "dependency TIDAK ada di pom pengukuran", kabari Claude.

## 2. Catatan penting

- **`mvn clean` wajib.** Data lama menunjukkan jumlah line per kelas berbeda antara folder Senior dan AI, padahal `src\main` keduanya identik. Penyebab yang paling mungkin: kelas di `target` dikompilasi oleh compiler yang berbeda (ekstensi Java VS Code vs javac Maven). `ukur.ps1` selalu menjalankan `mvn clean`.
- **Test `suspected-bug`.** Pada run lama Algorithms, Copilot menandai test yang gagal karena dugaan bug produksi dengan `@Tag("suspected-bug")`, lalu mengecualikannya di pom. Pom pengukuran kini mengecualikan tag itu secara seragam untuk semua sumber. Jumlahnya dilaporkan terpisah.

## 3. Satu run Copilot (ulangi 3 kali per proyek)

Urutan yang disarankan, selang-seling antarproyek: petclinic_run1, algo_run1, petclinic_run2, algo_run2, petclinic_run3, algo_run3.

**Folder sudah siap** di `run\<label>`: `src\test` kosong dan pom pengukuran sudah terpasang. Jangan menaruh folder lain di dalamnya.

**Buka VS Code**
1. File → Open Folder → `run\<label>`. Pakai jendela baru dan hanya folder ini.
   Selama run, nonaktifkan ekstensi **GitHub Copilot App Modernization** (Extensions → Disable). Ekstensi ini membuat skrip hook di `.github\modernize` yang bisa ikut aktif saat agen bekerja. Folder itu sudah aku pindahkan dari folder run ke `_to_delete`. Kalau muncul lagi, catat di log.
2. Buka Copilot Chat → **New Chat** (jangan melanjutkan chat lama).
3. Pilih mode **Agent** dan model yang **sama** untuk semua run.
4. Di pemilih tools (ikon obeng), matikan tool web atau fetch.
5. **Screenshot** pemilih model dan daftar tools, lalu simpan di `chat\<label>\`.
6. Catat versi VS Code (Help → About) dan versi ekstensi GitHub Copilot Chat.

**Jalankan**
1. Tempel **seluruh isi `prompt\prompt-v2.md`** tanpa diubah (sama untuk kedua proyek), lalu kirim. Catat **jam mulai**.
2. Jangan mengedit kode apa pun selama agen bekerja.
3. Kalau agen meminta izin menjalankan perintah, izinkan.
4. Kalau agen berhenti dan bertanya, minta konfirmasi, atau muncul tombol "Continue":
   - jawab hanya dengan kalimat ini: **`Lanjutkan sesuai prompt.`** (atau klik Continue);
   - hitung berapa kali kamu melakukannya.
   - Batasnya **5 kali**. Setelah dorongan ke-5, kalau agen berhenti lagi, run dianggap selesai.
5. Run selesai kalau agen menyatakan selesai, batas dorongan habis, atau agen macet karena error yang tidak bisa ia pulihkan. Catat **jam selesai** dan alasannya.

**Simpan**
1. Ekspor chat: Command Palette (Ctrl+Shift+P) → **Chat: Export Chat...** → simpan ke `chat\<label>\chat.json`.
2. Isi satu baris di `log-run.csv`.
3. Tulis 3–5 kalimat pengamatanmu sendiri di kolom catatan, selagi masih ingat. Ini bahan untuk komentar Reviewer A no. 1 dan 2.
4. Ukur:

   ```
   powershell -ExecutionPolicy Bypass -File .\ukur.ps1 -ProjectDir .\run\petclinic_run1 -Label petclinic_run1 -PomFile .\pom\pom-petclinic.xml
   ```

## 4. Setelah semua selesai

Kabari Claude di chat. Folder ini sudah terhubung, jadi `hasil`, `chat`, dan `log-run.csv` bisa langsung dibaca. Aku yang akan mengolah semua hasilnya:

- coverage dan mutation per run dan per kelas, plus median dan rentang;
- uji Wilcoxon per kelas;
- klasifikasi test bawaan petclinic (unit atau integrasi) dan daftar kelas yang dibandingkan;
- jumlah perintah Maven dan perbaikan error yang dilakukan agen, dihitung dari ekspor chat;
- penyebab selisih total line 1.534 vs 1.571, dari data `*_lama`;
- metrik statis kode test.

Untuk mencoba alurnya, kamu bisa mengirim hasil `petclinic_bawaan` dan `algo_bawaan` lebih dulu.
