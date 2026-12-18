package com.srss.backend.transaction.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.srss.backend.entity.Mahasiswa;
import com.srss.backend.entity.MataKuliah;
import com.srss.backend.exception.ServiceException;
import com.srss.backend.repository.MahasiswaRepository;
import com.srss.backend.repository.MataKuliahRepository;
import com.srss.backend.transaction.entity.KRSEntity;
import com.srss.backend.transaction.repository.KRSRepository;
import com.srss.backend.transaction.repository.NilaiRepository;

@Service
public class KRSService {

    @Autowired
    private KRSRepository krsRepository;

    @Autowired
    private NilaiRepository nilaiRepository;

    @Autowired
    private MahasiswaRepository mahasiswaRepository;

    @Autowired
    private MataKuliahRepository mataKuliahRepository;

    // Menampilkan semua data KRS
    public List<KRSEntity> getAllKRS() throws ServiceException {
        return krsRepository.findAll();
    }

    // Menampilkan KRS berdasarkan ID, hasilnya list berisi satu data
    public List<KRSEntity> getKRSById(Long id) throws ServiceException {
        KRSEntity krs = krsRepository.findById(id)
                .orElseThrow(() -> new ServiceException("KRS dengan ID " + id + " tidak ditemukan"));

        return Collections.singletonList(krs);
    }

    // Menambahkan data KRS
    public void saveKRS(KRSEntity krs) throws ServiceException {
        validateKRS(krs);

        Mahasiswa existingMahasiswa = mahasiswaRepository.findById(krs.getMahasiswa().getNim())
                .orElseThrow(() -> new ServiceException("Mahasiswa tidak ditemukan"));
        MataKuliah existingMataKuliah = mataKuliahRepository.findById(krs.getMataKuliah().getKodeMataKuliah())
                .orElseThrow(() -> new ServiceException("Mata kuliah tidak ditemukan"));

        if (krsRepository.existsByMahasiswa_NimAndMataKuliah_KodeMataKuliahAndTahunAkademik(
                existingMahasiswa.getNim(), existingMataKuliah.getKodeMataKuliah(), krs.getTahunAkademik())) {
            throw new ServiceException("Mahasiswa sudah mengambil mata kuliah ini di tahun akademik "
                    + krs.getTahunAkademik());
        }

        krs.setId(null);
        krs.setNoTransaksi(buatNoTransaksi());
        krs.setMahasiswa(existingMahasiswa);
        krs.setMataKuliah(existingMataKuliah);

        krsRepository.save(krs);
    }

    // Mengubah data KRS, ID dan nomor transaksi tetap memakai yang lama
    public void updateKRS(Long id, KRSEntity krs) throws ServiceException {
        KRSEntity existingKRS = krsRepository.findById(id)
                .orElseThrow(() -> new ServiceException("KRS dengan ID " + id + " tidak ditemukan"));

        validateKRS(krs);

        Mahasiswa existingMahasiswa = mahasiswaRepository.findById(krs.getMahasiswa().getNim())
                .orElseThrow(() -> new ServiceException("Mahasiswa tidak ditemukan"));
        MataKuliah existingMataKuliah = mataKuliahRepository.findById(krs.getMataKuliah().getKodeMataKuliah())
                .orElseThrow(() -> new ServiceException("Mata kuliah tidak ditemukan"));

        if (krsRepository.existsByMahasiswa_NimAndMataKuliah_KodeMataKuliahAndTahunAkademikAndIdNot(
                existingMahasiswa.getNim(), existingMataKuliah.getKodeMataKuliah(), krs.getTahunAkademik(), id)) {
            throw new ServiceException("Mahasiswa sudah mengambil mata kuliah ini di tahun akademik "
                    + krs.getTahunAkademik());
        }

        boolean relasiBerubah = !existingKRS.getMahasiswa().getNim().equals(existingMahasiswa.getNim())
                || !existingKRS.getMataKuliah().getKodeMataKuliah().equals(existingMataKuliah.getKodeMataKuliah())
                || !existingKRS.getTahunAkademik().equals(krs.getTahunAkademik());

        if (relasiBerubah && sudahAdaNilai(existingKRS)) {
            throw new ServiceException("KRS yang sudah punya nilai hanya bisa diubah semesternya");
        }

        krs.setId(existingKRS.getId());
        krs.setNoTransaksi(existingKRS.getNoTransaksi());
        krs.setMahasiswa(existingMahasiswa);
        krs.setMataKuliah(existingMataKuliah);

        krsRepository.save(krs);
    }

    // Menghapus data KRS berdasarkan ID
    public void deleteKRSById(Long id) throws ServiceException {
        KRSEntity existingKRS = krsRepository.findById(id)
                .orElseThrow(() -> new ServiceException("KRS dengan ID " + id + " tidak ditemukan"));

        if (sudahAdaNilai(existingKRS)) {
            throw new ServiceException("KRS tidak bisa dihapus karena nilainya sudah diinput");
        }

        krsRepository.deleteById(id);
    }

    // Membuat nomor transaksi dari tanggal hari ini + angka acak
    private String buatNoTransaksi() {
        LocalDate today = LocalDate.now();
        String dateString = today.format(DateTimeFormatter.ofPattern("ddMMyyyy"));
        Random rand = new Random();

        String noTransaksi = dateString + String.valueOf(rand.nextInt(1000));

        // Kalau nomornya kebetulan sudah dipakai, acak lagi
        while (krsRepository.existsByNoTransaksi(noTransaksi)) {
            noTransaksi = dateString + String.valueOf(rand.nextInt(1000));
        }

        return noTransaksi;
    }

    // Mengecek apakah KRS ini sudah punya nilai
    private boolean sudahAdaNilai(KRSEntity krs) {
        return nilaiRepository.existsByMahasiswa_NimAndMataKuliah_KodeMataKuliahAndTahunAkademik(
                krs.getMahasiswa().getNim(), krs.getMataKuliah().getKodeMataKuliah(), krs.getTahunAkademik());
    }

    // Validasi input tidak boleh kosong
    private void validateKRS(KRSEntity krs) throws ServiceException {
        if (krs.getMahasiswa() == null || krs.getMahasiswa().getNim() == null
                || krs.getMahasiswa().getNim().isBlank()) {
            throw new ServiceException("Mahasiswa tidak boleh kosong");
        }

        if (krs.getMataKuliah() == null || krs.getMataKuliah().getKodeMataKuliah() == null
                || krs.getMataKuliah().getKodeMataKuliah().isBlank()) {
            throw new ServiceException("Mata kuliah tidak boleh kosong");
        }

        if (krs.getSemester() == null || krs.getSemester() < 1 || krs.getSemester() > 14) {
            throw new ServiceException("Semester harus antara 1 sampai 14");
        }

        if (krs.getTahunAkademik() == null || !krs.getTahunAkademik().matches("[0-9]{4}/[0-9]{4}")) {
            throw new ServiceException("Tahun akademik harus berformat seperti 2026/2027");
        }
    }
}
