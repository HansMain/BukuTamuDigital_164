# Buku Tamu Digital 164 (BuTaDi 164)

Aplikasi Android native berbasis **Kotlin** untuk pencatatan, pengelolaan, pencarian, dan rekapitulasi data kunjungan tamu secara digital menggunakan database lokal **Room (SQLite)**. Proyek ini dikembangkan untuk memenuhi tugas **UTS Pemrograman Aplikasi Bergerak (PAB)**.

---

## Fitur Utama

### 1. Autentikasi & Manajemen Sesi
- **Registrasi Akun (`RegisterActivity`)**: Validasi field wajib isi, panjang password minimal 6 karakter, kecocokan konfirmasi password, serta validasi `username` unik di database.
- **Login (`LoginActivity`)**: Verifikasi kredensial terhadap database lokal Room.
- **Auto-Login & Session (`SessionManager`)**: Menyimpan status login, `user_id`, dan `username` menggunakan `SharedPreferences` sehingga pengguna tidak perlu login ulang saat membuka aplikasi.
- **Logout**: Keluar dari sesi aktif dengan dialog konfirmasi dan penghapusan sesi.

### 2. Dashboard & Rekapitulasi Harian (`DashboardActivity`)
- Menyapa pengguna yang sedang login beserta informasi tanggal hari ini dalam format lokal Indonesia (`id_ID`).
- Menampilkan statistik ringkas:
  - **Jumlah Tamu Hari Ini** (dihitung berdasarkan rentang waktu `00:00:00` – `23:59:59`).
  - **Total Keseluruhan Tamu** yang pernah dicatat oleh akun tersebut.
- **Rekap Kunjungan per Tanggal**: Pengelompokan otomatis jumlah kunjungan tamu berdasarkan tanggal.
- Akses cepat ke **Daftar Tamu** dan **Tambah Tamu**.

### 3. Manajemen Data Tamu / CRUD (`GuestListActivity` & `GuestFormActivity`)
- **Tambah Tamu (Create)**: Input **Nama**, **Alamat**, dan **Keperluan** dengan pencatatan waktu kunjungan (`timestamp`) otomatis menggunakan `System.currentTimeMillis()`.
- **Daftar Tamu (Read)**: Menampilkan daftar tamu terurut dari kunjungan terbaru menggunakan `RecyclerView`, lengkap dengan tampilan *empty state* jika data kosong.
- **Ubah Data Tamu (Update)**: Memperbarui informasi tamu dengan tetap mempertahankan waktu kunjungan awal yang tercatat.
- **Hapus Data Tamu (Delete)**: Menghapus data tamu dari halaman daftar maupun halaman edit dengan dialog konfirmasi.

### 4. Pencarian Real-Time
- Pencarian langsung (*real-time search*) menggunakan `TextWatcher` berdasarkan **nama**, **alamat**, maupun **keperluan** tamu, dilengkapi tombol hapus pencarian (*clear search*).

### 5. Isolasi Data Multi-User
- Setiap catatan tamu terikat pada `user_id` dengan relasi *Foreign Key* (`ON DELETE CASCADE`), sehingga data tamu antar akun terpisah sepenuhnya.

---

## Teknologi & Spesifikasi

| Komponen | Detail |
| :--- | :--- |
| **Bahasa Pemrograman** | Kotlin `2.0.21` |
| **Android Gradle Plugin (AGP)** | `8.8.0` |
| **Gradle Wrapper** | `9.5.0` |
| **Min SDK** | API 24 (Android 7.0 Nougat) |
| **Compile & Target SDK** | API 35 (Android 15) |
| **Java / JVM Target** | Java 17 |
| **UI & Styling** | XML Layouts, ViewBinding, Material Components `1.12.0`, ConstraintLayout, RecyclerView, Font Poppins |
| **Database Lokal** | AndroidX Room `2.6.1` (SQLite) + KSP `2.0.21-1.0.27` |
| **Asynchronous** | Kotlin Coroutines (`lifecycle-runtime-ktx 2.8.7`) |
| **Session Management** | Android `SharedPreferences` |

---

## Struktur Proyek

```text
BukuTamuDigital_164/
├── app/
│   ├── build.gradle.kts                  # Konfigurasi modul app & dependensi
│   ├── proguard-rules.pro                # Aturan ProGuard
│   └── src/main/
│       ├── AndroidManifest.xml           # Deklarasi aplikasi & 5 Activity
│       ├── java/uts/pab/butadi_164/
│       │   ├── data/
│       │   │   ├── AppDatabase.kt        # Konfigurasi singleton RoomDatabase (buku_tamu_db_164)
│       │   │   ├── User.kt               # Entity tabel user_164
│       │   │   ├── UserDao.kt            # Query register & login user
│       │   │   ├── Guest.kt              # Entity tabel guest_164 (FK ke user_164)
│       │   │   └── GuestDao.kt           # Query CRUD, search, dan rekap harian tamu
│       │   ├── ui/
│       │   │   ├── LoginActivity.kt      # Layar login (Launcher)
│       │   │   ├── RegisterActivity.kt   # Layar registrasi akun baru
│       │   │   ├── DashboardActivity.kt  # Layar utama & statistik rekap tamu
│       │   │   ├── GuestListActivity.kt  # Daftar tamu + pencarian real-time
│       │   │   ├── GuestFormActivity.kt  # Form tambah, edit, & hapus tamu
│       │   │   └── GuestAdapter.kt       # Adapter RecyclerView item tamu
│       │   └── utils/
│       │       ├── DateUtils.kt          # Utilitas format tanggal/waktu lokal Indonesia
│       │       └── SessionManager.kt     # Pengelola sesi login (SharedPreferences)
│       └── res/
│           ├── drawable/                 # Aset ikon launcher
│           ├── font/                     # Konfigurasi downloadable font Poppins
│           ├── layout/                   # Layout XML untuk 5 Activity & item_guest
│           ├── mipmap-anydpi-v26/        # Adaptive launcher icon
│           └── values/                   # Warna, tema, string, dan sertifikat font
├── gradle/
│   ├── libs.versions.toml                # Gradle Version Catalog
│   ├── gradle-daemon-jvm.properties      # Konfigurasi toolchain JVM Gradle Daemon
│   └── wrapper/                          # Gradle Wrapper JAR & properties
├── build.gradle.kts                      # Konfigurasi plugin root project
├── gradle.properties                     # Properti Gradle & AndroidX
├── settings.gradle.kts                   # Konfigurasi repository & modul (:app)
├── gradlew / gradlew.bat                 # Skrip Gradle Wrapper (Linux/macOS & Windows)
├── .gitignore                            # Daftar file lokal, .env, & build yang diabaikan
└── README.md                             # Dokumentasi proyek
```

---

## Skema Database Lokal (Room / SQLite)

Nama database: **`buku_tamu_db_164`** (versi `1`)

### Tabel `user_164`
| Kolom | Tipe | Keterangan |
| :--- | :--- | :--- |
| `id` | `INTEGER` | Primary Key (`autoGenerate = true`) |
| `username` | `TEXT` | Unique Index |
| `password` | `TEXT` | Password akun pengguna |

### Tabel `guest_164`
| Kolom | Tipe | Keterangan |
| :--- | :--- | :--- |
| `id` | `INTEGER` | Primary Key (`autoGenerate = true`) |
| `user_id` | `INTEGER` | Foreign Key → `user_164(id)` (`ON DELETE CASCADE`), Indexed |
| `nama` | `TEXT` | Nama lengkap tamu |
| `alamat` | `TEXT` | Alamat / instansi asal tamu |
| `keperluan` | `TEXT` | Tujuan atau keperluan kunjungan |
| `timestamp` | `INTEGER` (`Long`) | Waktu kunjungan dalam milidetik (`System.currentTimeMillis()`) |

---

## Alur Navigasi Aplikasi

```text
LoginActivity (Launcher)
 ├──► RegisterActivity ──► (Kembali ke Login)
 └──► DashboardActivity
       ├──► GuestListActivity ──► GuestFormActivity (Tambah / Edit / Hapus)
       ├──► GuestFormActivity (Tambah Cepat)
       └──► Logout ──► LoginActivity
```

---

## Panduan Setup & Menjalankan Proyek

### Prasyarat
Pastikan perangkat pengembangan sudah memiliki:
1. **Android Studio** terbaru yang mendukung AGP `8.8.0` (misalnya Android Studio Ladybug Feature Drop / Meerkat atau lebih baru).
2. **Android SDK Platform 35** (`compileSdk = 35`) dan Android SDK Build-Tools.
3. **JDK 17** atau lebih baru (catatan: `gradle/gradle-daemon-jvm.properties` menentukan `toolchainVersion=25`; sesuaikan atau gunakan JDK yang kompatibel di Android Studio *Settings → Build, Execution, Deployment → Build Tools → Gradle* jika diperlukan).
4. **Android Emulator** (API 24+) atau **Perangkat Android Fisik** dengan *USB Debugging* aktif.

### Langkah-Langkah Setup

#### 1. Clone Repository
```bash
git clone https://github.com/HansMain/BukuTamuDigital_164.git
cd BukuTamuDigital_164
```

#### 2. Buka Proyek di Android Studio
1. Buka **Android Studio** → pilih **Open**.
2. Arahkan ke folder hasil clone `BukuTamuDigital_164`.
3. Tunggu proses **Gradle Sync** selesai dan seluruh dependensi terunduh.

#### 3. Konfigurasi `local.properties`
File `local.properties` sengaja **tidak disertakan** di repository (`.gitignore`) karena menyimpan path Android SDK yang spesifik per komputer.
- Secara default, **Android Studio akan membuat file ini secara otomatis** saat proyek dibuka.
- Jika membangun melalui CLI sebelum membuka di Android Studio, buat file `local.properties` di root proyek dengan isi:

**Windows:**
```properties
sdk.dir=C\:\\Users\\<NAMA_USER>\\AppData\\Local\\Android\\Sdk
```

**macOS:**
```properties
sdk.dir=/Users/<NAMA_USER>/Library/Android/sdk
```

**Linux:**
```properties
sdk.dir=/home/<NAMA_USER>/Android/Sdk
```

> **Catatan Environment / Secret:** Aplikasi ini berjalan sepenuhnya secara **offline/lokal** menggunakan Room Database, sehingga **tidak memerlukan file `.env` maupun API key eksternal** untuk dijalankan.

#### 4. Jalankan Aplikasi
**Melalui Android Studio:**
1. Pilih Emulator atau perangkat Android fisik pada toolbar.
2. Klik tombol **Run** (`Shift + F10` di Windows/Linux atau `Ctrl + R` di macOS).

**Melalui Command Line (Gradle Wrapper):**

Windows (PowerShell / CMD):
```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat installDebug
```

Linux / macOS:
```bash
./gradlew assembleDebug
./gradlew installDebug
```

#### 5. Menjalankan Unit Test & Instrumented Test
```bash
# Unit test lokal
./gradlew test

# Instrumented test (membutuhkan emulator/device aktif)
./gradlew connectedAndroidTest
```

---

## Cara Menggunakan Aplikasi Pertama Kali
1. Buka aplikasi → di halaman **Login**, klik **Daftar / Register** untuk membuat akun baru (password minimal 6 karakter).
2. Login menggunakan `username` dan `password` yang baru didaftarkan.
3. Di **Dashboard**, lihat ringkasan tamu harian atau tekan tombol tambah tamu untuk mulai mencatat kunjungan.
4. Buka **Daftar Tamu** untuk melihat seluruh riwayat kunjungan, mencari tamu lewat kolom pencarian, mengedit, atau menghapus data.

---

## Catatan Keamanan & Privasi
- Seluruh file lokal, konfigurasi sensitif, file environment (`.env*`), `local.properties`, folder IDE (`.idea/`), keystore (`*.jks`, `*.keystore`), dan hasil build (`build/`, `.gradle/`) telah dikecualikan melalui `.gitignore`.
- Proyek ini dibuat untuk tujuan pembelajaran/akademis (**UTS PAB**), sehingga autentikasi menggunakan penyimpanan lokal Room Database tanpa backend eksternal.
