-- Data contoh untuk demo Sistem Pengisian KRS.
-- Jalankan backend sekali dulu supaya tabelnya terbentuk,
-- lalu import file ini lewat phpMyAdmin.
-- PERHATIAN: semua data lama di database srss akan dihapus.

USE srss;

DELETE FROM nilai;
DELETE FROM krs;
DELETE FROM mahasiswa;
DELETE FROM mata_kuliah;
DELETE FROM dosen;

INSERT INTO mahasiswa (nim, nama, jurusan, jenis_kelamin, alamat) VALUES
('2411500001', 'Andi Pratama',   'Teknik Informatika',    'Laki-laki', 'Jakarta Selatan'),
('2411500002', 'Siti Rahmawati', 'Teknik Informatika',    'Perempuan', 'Tangerang'),
('2411500003', 'Bagas Saputra',  'Sistem Informasi',      'Laki-laki', 'Depok'),
('2411500004', 'Dewi Lestari',   'Sistem Informasi',      'Perempuan', 'Jakarta Barat'),
('2411500005', 'Fajar Nugroho',  'Manajemen Informatika', 'Laki-laki', 'Bekasi');

INSERT INTO dosen (nidn, nama, email, no_telepon, alamat, bidang_keahlian) VALUES
('0301018001', 'Hadi Santoso, M.Kom.', 'hadi@example.com', '081200000001', 'Jakarta Selatan', 'Pemrograman Java'),
('0302028002', 'Rina Wulandari, M.Kom.', 'rina@example.com', '081200000002', 'Tangerang', 'Basis Data'),
('0303038003', 'Yusuf Maulana, M.T.I.', 'yusuf@example.com', '081200000003', 'Depok', 'Keamanan Jaringan');

INSERT INTO mata_kuliah (kode_mata_kuliah, nama_mata_kuliah, sks, semester, program_studi, deskripsi, nidn) VALUES
('MK101', 'Pemrograman Java Web', 3, 5, 'Teknik Informatika', 'Membuat aplikasi web dengan Spring Boot', '0301018001'),
('MK102', 'Basis Data',           3, 3, 'Teknik Informatika', 'Perancangan dan pengelolaan database relasional', '0302028002'),
('MK103', 'Keamanan Jaringan',    2, 5, 'Sistem Informasi',   'Dasar keamanan jaringan komputer', '0303038003'),
('MK104', 'Matematika Diskrit',   3, 2, 'Teknik Informatika', 'Logika, himpunan, dan teori graf', '0302028002');

INSERT INTO krs (id, no_transaksi, nim, kode_matkul, semester, tahun_akademik) VALUES
(1, '18122026101', '2411500001', 'MK101', 5, '2026/2027'),
(2, '18122026254', '2411500001', 'MK103', 5, '2026/2027'),
(3, '18122026387', '2411500002', 'MK101', 5, '2026/2027'),
(4, '18122026412', '2411500003', 'MK102', 3, '2026/2027'),
(5, '18122026598', '2411500004', 'MK103', 5, '2026/2027');

-- Nilai akhir = tugas 30% + UTS 30% + UAS 40%
INSERT INTO nilai (id, no_transaksi, nim, kode_matkul, nidn, tahun_akademik,
                   nilai_tugas, nilai_uts, nilai_uas, nilai_akhir, grade) VALUES
(1, '18122026133', '2411500001', 'MK101', '0301018001', '2026/2027', 85, 80, 90, 85.5, 'A'),
(2, '18122026276', '2411500002', 'MK101', '0301018001', '2026/2027', 75, 70, 78, 74.7, 'B'),
(3, '18122026845', '2411500003', 'MK102', '0302028002', '2026/2027', 60, 65, 70, 65.5, 'B-');
