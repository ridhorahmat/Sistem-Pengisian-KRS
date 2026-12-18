# Sistem Pengisian KRS

Aplikasi data akademik untuk UAS Pemrograman Java Web dan Enterprise. Backend berupa REST API (Spring Boot + JPA + MySQL), frontend memakai Spring Boot + Thymeleaf dan memanggil backend lewat `RestTemplate`.

| Bagian | Isi |
|---|---|
| Data master | Mahasiswa, Dosen, Mata Kuliah |
| Data transaksi | KRS, Nilai |
| Backend | folder `backend`, port 8090 |
| Frontend | folder `frontend-mahasiswa`, port 8081 |

## Cara menjalankan

Yang dibutuhkan: JDK 21 atau lebih baru dan MySQL/XAMPP dengan user `root` tanpa password. Kalau password MySQL berbeda, ubah di `backend/src/main/resources/application.properties`.

1. Nyalakan MySQL.
2. Jalankan backend. Database `srss` dan tabelnya dibuat otomatis.

   ```
   cd backend
   mvnw.cmd spring-boot:run
   ```

3. Import `docs/data-contoh.sql` lewat phpMyAdmin. File ini **menghapus data lama** di database `srss`.
4. Jalankan frontend di terminal lain.

   ```
   cd frontend-mahasiswa
   mvnw.cmd spring-boot:run
   ```

5. Buka http://localhost:8081

## Rancangan data

```mermaid
erDiagram
    MAHASISWA ||--o{ KRS : mengambil
    MATA_KULIAH ||--o{ KRS : diambil
    MAHASISWA ||--o{ NILAI : menerima
    MATA_KULIAH ||--o{ NILAI : dinilai
    DOSEN ||--o{ MATA_KULIAH : mengajar
    DOSEN ||--o{ NILAI : memberi

    MAHASISWA {
        varchar nim PK
        varchar nama
        varchar jurusan
        varchar jenis_kelamin
        varchar alamat
    }
    DOSEN {
        varchar nidn PK
        varchar nama
        varchar email
        varchar no_telepon
        varchar alamat
        varchar bidang_keahlian
    }
    MATA_KULIAH {
        varchar kode_mata_kuliah PK
        varchar nama_mata_kuliah
        int sks
        int semester
        varchar program_studi
        varchar deskripsi
        varchar nidn FK
    }
    KRS {
        bigint id PK
        varchar no_transaksi UK
        varchar nim FK
        varchar kode_matkul FK
        int semester
        varchar tahun_akademik
    }
    NILAI {
        bigint id PK
        varchar no_transaksi UK
        varchar nim FK
        varchar kode_matkul FK
        varchar nidn FK
        varchar tahun_akademik
        double nilai_tugas
        double nilai_uts
        double nilai_uas
        double nilai_akhir
        varchar grade
    }
```

## Endpoint

Kelima data memakai pola yang sama. Alamat dasarnya `/mahasiswa`, `/dosen`, `/mata-kuliah`, `/krs`, dan `/nilai`.

| Method | Endpoint | Fungsi |
|---|---|---|
| GET | `/getAll` | Menampilkan semua data |
| GET | `/getById/{id}` (master) atau `/getById?id={id}` (transaksi) | Menampilkan satu data |
| POST | `/add` | Menambah data |
| PUT | `/update/{id}` | Mengubah data |
| DELETE | `/deleteById/{id}` | Menghapus data |

Semua response membawa `responseCode` dan `responseMessage`: 200 kalau berhasil, 400 kalau data ditolak, 500 kalau ada error di server.

## Aturan transaksi

- Nomor transaksi dibuat otomatis dari tanggal dan angka acak, contohnya `18122026387`. Kalau nomornya sudah dipakai, diacak lagi.
- Setiap mata kuliah punya satu dosen pengampu.
- Mahasiswa tidak bisa mengambil mata kuliah yang sama dua kali di tahun akademik yang sama.
- Nilai hanya bisa diinput kalau mahasiswa sudah mengambil mata kuliahnya di KRS.
- Nilai akhir = tugas 30% + UTS 30% + UAS 40%.
- Grade: A (85), A- (80), B+ (75), B (70), B- (65), C (60), D (45), E (di bawah 45).
- KRS yang sudah punya nilai tidak bisa dihapus, dan yang bisa diubah hanya semesternya.
- Data master yang masih dipakai data lain tidak bisa dihapus.

## Pengujian

- **Postman:** import `docs/SRSS.postman_collection.json`, lalu klik Run collection. Data uji dibuat dan dihapus sendiri.
- **Unit test:** jalankan `mvnw.cmd test` di folder `backend`. MySQL harus menyala.

Bahan untuk presentasi ada di `docs/CATATAN-PRESENTASI.md`.
