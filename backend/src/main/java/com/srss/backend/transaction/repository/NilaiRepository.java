package com.srss.backend.transaction.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.srss.backend.transaction.entity.NilaiEntity;

@Repository
public interface NilaiRepository extends JpaRepository<NilaiEntity, Long> {

    // Mengecek apakah nomor transaksi sudah dipakai
    boolean existsByNoTransaksi(String noTransaksi);

    // Mengecek apakah nilai mahasiswa untuk mata kuliah itu sudah ada
    boolean existsByMahasiswa_NimAndMataKuliah_KodeMataKuliahAndTahunAkademik(
            String nim, String kodeMataKuliah, String tahunAkademik);

    // Sama seperti di atas, tapi mengabaikan data yang sedang diubah
    boolean existsByMahasiswa_NimAndMataKuliah_KodeMataKuliahAndTahunAkademikAndIdNot(
            String nim, String kodeMataKuliah, String tahunAkademik, Long id);

}
