# MeteranApp

Aplikasi **Pencatatan Meteran Listrik dan Air** berbasis Kotlin + Swing.  
Memudahkan pengguna untuk mencatat angka meteran tiap bulan, menghitung selisih pemakaian, estimasi biaya, dan menampilkan grafik pemakaian per jenis serta estimasi biaya.

---

## Fitur

1. **Input Data Meteran**
    - Pilih jenis: **Listrik** / **Air**
    - Input bulan, angka awal, angka akhir
    - Hitung otomatis selisih & biaya berdasarkan tarif

2. **Tarif Fleksibel**
    - Tarif default: Listrik = 1500 / kWh, Air = 750 / m³
    - Bisa diubah langsung di form tanpa ubah kode

3. **Manajemen Data**
    - Simpan, update, hapus catatan meteran
    - Tabel menampilkan: ID, Jenis, Bulan, Awal, Akhir, Selisih, Biaya

4. **Grafik Interaktif**
    - Grafik pemakaian per jenis (Listrik / Air)
    - Grafik estimasi biaya per bulan
    - Tampilan nyaman, tabbed panel, langsung di MainFrame

5. **Export .jar**
    - Bisa di-build menjadi executable `.jar`

---

## Struktur Project
MeteranApp/ ├─ app/ │  ├─ src/main/kotlin/ │  │  ├─ app/App.kt          # Entry point │  │  ├─ model/Meteran.kt    # Data model │  │  ├─ dao/MeteranDao.kt   # CRUD database │  │  └─ view/               # GUI Swing + grafik │  │     ├─ MainFrame.kt │  │     ├─ GrafikFrame.kt │  │     └─ GrafikBiayaFrame.kt ├─ build.gradle.kts ├─ settings.gradle.kts └─ README.md


---

## Cara Build

1. Pastikan **JDK 17+** dan **Gradle** terinstall
2. Buka terminal di folder project
3. Jalankan:

```bash
gradle clean build
.jar akan tersedia di:


app/build/libs/MeteranApp-1.0.jar
Cara Pakai
Jalankan .jar dengan double-click atau:

Bash
java -jar MeteranApp-1.0.jar
Masukkan data meteran
Tekan tombol Simpan / Update / Hapus
Klik tombol Tampilkan Grafik untuk melihat pemakaian & estimasi biaya
Teknologi
Kotlin
Swing (GUI)
MySQL (Database)
XChart (Grafik)
Gradle (Build system)
Catatan
Pastikan database MySQL sudah aktif dan sesuaikan MeteranDao.kt dengan konfigurasi koneksi kamu
Grafik otomatis menyesuaikan data di tabel