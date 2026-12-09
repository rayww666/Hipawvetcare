# Hi Paw VetCare 🐾

**Sistem Informasi Layanan Klinik Hewan Terintegrasi Berbasis Platform Digital**

Hi Paw VetCare adalah aplikasi desktop berbasis Java yang dikembangkan untuk membantu pengelolaan operasional klinik hewan. Aplikasi ini bertujuan untuk mengintegrasikan proses administrasi klinik, pengelolaan data pelanggan dan hewan, reservasi, layanan, serta pengelolaan informasi klinik.

Project ini dikembangkan sebagai bagian dari Tugas Besar mata kuliah di Program Studi Software Engineering.

---

## 1. Tech Stack

Teknologi yang digunakan dalam project ini:

| Teknologi | Kegunaan |
|---|---|
| Java | Bahasa pemrograman utama |
| Java Swing | Membangun antarmuka desktop |
| MySQL / MariaDB | Database |
| JDBC | Menghubungkan Java dengan database |
| Maven | Dependency management dan build |
| NetBeans IDE | IDE pengembangan |
| Git & GitHub | Version control dan kolaborasi |

---

## 2. Project Structure

Project menggunakan pemisahan tanggung jawab antara Model, View, Controller, Service, dan Repository.

Struktur package utama:

```text
src/
└── main/
    └── java/
        └── com/mycompany/hipawvetcare/
            │
            ├── Main.java
            │
            ├── model/
            │   ├── User.java
            │   ├── Hewan.java
            │   ├── Layanan.java
            │   └── Role.java
            │
            ├── view/
            │   ├── LoginFrame.java
            │   ├── RegisterFrame.java
            │   └── CustomerFrame.java
            │
            ├── controller/
            │   ├── AuthController.java
            │   ├── HewanController.java
            │   └── LayananController.java
            │
            ├── service/
            │   ├── IAuthService.java
            │   ├── AuthService.java
            │   ├── IHewanService.java
            │   ├── HewanService.java
            │   ├── ILayananService.java
            │   └── LayananService.java
            │
            ├── repository/
            │   ├── IUserRepository.java
            │   ├── UserRepository.java
            │   ├── IHewanRepository.java
            │   ├── HewanRepository.java
            │   ├── ILayananRepository.java
            │   └── LayananRepository.java
            │
            └── database/
                └── DatabaseConnection.java
```

*Catatan: Struktur di atas merupakan gambaran package dan class. Sesuaikan dengan struktur aktual di repository jika ada perubahan.*

### Responsibilities

**Model**
- Menyimpan representasi data aplikasi.
- Contoh: `User`, `Hewan`, dan `Layanan`.

**View**
- Menampilkan antarmuka aplikasi menggunakan Java Swing.
- Menerima input dari pengguna.
- Menampilkan hasil proses aplikasi.

**Controller**
- Menjadi penghubung antara View dan Service.
- Menerima permintaan dari View dan meneruskannya ke Service.

**Service**
- Menangani business logic aplikasi.
- Memproses aturan sebelum meneruskan operasi ke Repository.

**Repository**
- Menangani komunikasi dengan database.
- Menjalankan query SQL menggunakan JDBC.
- Contoh: `addLayanan()`, `getAllLayanan()`, dan `getHewanByUserId()`.

**Database**
- Mengelola koneksi aplikasi dengan MySQL/MariaDB.

---

## 3. Database Setup

Database yang digunakan:

```sql
CREATE DATABASE db_hipaw_vetcare;
```

### Setup Database

1. Jalankan Apache dan MySQL melalui XAMPP.
2. Buka phpMyAdmin melalui `http://localhost/phpmyadmin`.
3. Buat database bernama `db_hipaw_vetcare`.
4. Import file SQL database apabila sudah tersedia di repository.
5. Pastikan konfigurasi koneksi database pada `DatabaseConnection.java` sesuai dengan konfigurasi lokal masing-masing developer.

### Database Configuration

Periksa konfigurasi berikut pada `DatabaseConnection.java`:

- Database URL
- Username MySQL
- Password MySQL
- Database name

Jangan melakukan commit terhadap password database pribadi atau informasi kredensial lainnya.

---

## 4. How to Run

### Prerequisites

Pastikan sudah menginstal:
- JDK sesuai versi yang digunakan project.
- NetBeans IDE atau IDE Java lainnya.
- XAMPP (MySQL/MariaDB).
- Git.

### Running the Application

1. Clone repository:

```bash
git clone https://github.com/rayww666/Hipawvetcare.git
```

2. Masuk ke folder project:

```bash
cd Hipawvetcare
```

3. Buka project menggunakan NetBeans.

4. Pastikan Maven berhasil melakukan dependency resolution.

5. Jalankan MySQL melalui XAMPP.

6. Pastikan database `db_hipaw_vetcare` sudah dibuat dan dikonfigurasi.

7. Jalankan aplikasi melalui `Main.java`.

---

## 5. Development Guidelines

Untuk menjaga konsistensi kode, seluruh kolaborator diharapkan mengikuti aturan berikut.

### Naming Convention

| Element | Convention | Example |
|---|---|---|
| Class | PascalCase | `LayananRepository` |
| Method | camelCase | `getAllLayanan()` |
| Variable | camelCase | `layananList` |
| Constant | UPPER_SNAKE_CASE | `MAX_RETRY` |
| Interface | Prefix I | `ILayananRepository` |

### Architecture Rules

1. View tidak boleh menjalankan query SQL secara langsung.
2. Repository bertanggung jawab atas operasi database.
3. Service bertanggung jawab atas business logic.
4. Controller menjadi penghubung antara View dan Service.
5. Gunakan interface untuk Repository dan Service sesuai pola yang sudah diterapkan.
6. Hindari menulis business logic di dalam View.
7. Gunakan `PreparedStatement` untuk menjalankan query SQL.
8. Gunakan `try-with-resources` untuk mengelola koneksi dan resource JDBC.

### Important Notes

- Gunakan nama class dan method yang konsisten dengan struktur project.
- Jangan membuat class baru tanpa memeriksa apakah class dengan fungsi serupa sudah tersedia.
- Jika mengubah struktur database, komunikasikan perubahan kepada seluruh anggota tim.
- Pastikan perubahan kode tidak merusak fitur yang sudah ada.

---

## 6. Git Collaboration Workflow

Untuk menghindari konflik saat bekerja bersama, ikuti workflow berikut.

### Before Starting Work

Selalu tarik perubahan terbaru dari GitHub:

```bash
git pull origin main
```

### After Making Changes

Periksa perubahan:

```bash
git status
```

Tambahkan file yang ingin di-commit:

```bash
git add .
```

Buat commit:

```bash
git commit -m "feat: add layanan repository"
```

Push perubahan:

```bash
git push origin main
```

### Commit Message Convention

Gunakan format berikut:

| Prefix | Kegunaan | Example |
|---|---|---|
| `feat:` | Menambahkan fitur | `feat: add layanan management` |
| `fix:` | Memperbaiki bug | `fix: fix login validation` |
| `refactor:` | Merapikan struktur kode | `refactor: simplify auth service` |
| `docs:` | Mengubah dokumentasi | `docs: update README` |
| `style:` | Perubahan formatting | `style: format repository classes` |

### Collaboration Rules

- Selalu lakukan `git pull` sebelum mulai bekerja.
- Jangan mengubah file yang sedang dikerjakan anggota lain tanpa koordinasi.
- Hindari melakukan commit terhadap file yang tidak diperlukan.
- Jangan commit file konfigurasi pribadi, kredensial, atau file hasil build.
- Komunikasikan perubahan pada database dan struktur class kepada tim.
- Pastikan aplikasi dapat dijalankan sebelum melakukan push.

---

## 7. Current Development Progress

Project masih dalam tahap pengembangan.

Beberapa bagian yang sedang dikembangkan meliputi:

- Authentication dan user management.
- Pengelolaan data hewan.
- Pengelolaan layanan klinik.
- Reservasi layanan.
- Pengelolaan jadwal dokter.
- Pengelolaan data klinik lainnya.

Implementasi fitur dapat berubah mengikuti perkembangan project dan pembagian tugas tim.

---

## 8. Contributors

Project ini dikembangkan secara kolaboratif oleh mahasiswa Software Engineering Telkom University Surabaya.

Setiap anggota tim diharapkan mengikuti struktur arsitektur dan development guidelines agar integrasi kode dapat berjalan dengan baik.

---

**Hi Paw VetCare — Making Pet Clinic Management Easier. 🐾**
