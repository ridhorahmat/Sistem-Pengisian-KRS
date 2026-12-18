package com.srss.backend.transaction.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.srss.backend.entity.Dosen;
import com.srss.backend.entity.Mahasiswa;
import com.srss.backend.entity.MataKuliah;
import com.srss.backend.exception.ServiceException;
import com.srss.backend.repository.DosenRepository;
import com.srss.backend.repository.MahasiswaRepository;
import com.srss.backend.repository.MataKuliahRepository;
import com.srss.backend.transaction.entity.NilaiEntity;
import com.srss.backend.transaction.repository.KRSRepository;
import com.srss.backend.transaction.repository.NilaiRepository;

@Service
public class NilaiService {

    // Bobot penilaian, totalnya harus 1
    private static final double BOBOT_TUGAS = 0.3;
    private static final double BOBOT_UTS = 0.3;
    private static final double BOBOT_UAS = 0.4;

    @Autowired
    private NilaiRepository nilaiRepository;

    @Autowired
    private KRSRepository krsRepository;

    @Autowired
    private MahasiswaRepository mahasiswaRepository;

    @Autowired
    private MataKuliahRepository mataKuliahRepository;

    @Autowired
    private DosenRepository dosenRepository;

    // Menampilkan semua data nilai
    public List<NilaiEntity> getAllNilai() throws ServiceException {
        return nilaiRepository.findAll();
    }

    // Menampilkan nilai berdasarkan ID, hasilnya list berisi satu data
    public List<NilaiEntity> getNilaiById(Long id) throws ServiceException {
        NilaiEntity nilai = nilaiRepository.findById(id)
                .orElseThrow(() -> new ServiceException("Nilai dengan ID " + id + " tidak ditemukan"));

        return Collections.singletonList(nilai);
    }

    // Menambahkan data nilai
    public void saveNilai(NilaiEntity nilai) throws ServiceException {
        validateNilai(nilai);

        if (nilaiRepository.existsByMahasiswa_NimAndMataKuliah_KodeMataKuliahAndTahunAkademik(
                nilai.getMahasiswa().getNim(), nilai.getMataKuliah().getKodeMataKuliah(),
                nilai.getTahunAkademik())) {
            throw new ServiceException("Nilai mahasiswa untuk mata kuliah ini sudah diinput");
        }

        isiRelasi(nilai);
        hitungNilai(nilai);

        nilai.setId(null);
        nilai.setNoTransaksi(buatNoTransaksi());

        nilaiRepository.save(nilai);
    }

    // Mengubah data nilai, ID dan nomor transaksi tetap memakai yang lama
    public void updateNilai(Long id, NilaiEntity nilai) throws ServiceException {
        NilaiEntity existingNilai = nilaiRepository.findById(id)
                .orElseThrow(() -> new ServiceException("Nilai dengan ID " + id + " tidak ditemukan"));

        validateNilai(nilai);

        if (nilaiRepository.existsByMahasiswa_NimAndMataKuliah_KodeMataKuliahAndTahunAkademikAndIdNot(
                nilai.getMahasiswa().getNim(), nilai.getMataKuliah().getKodeMataKuliah(),
                nilai.getTahunAkademik(), id)) {
            throw new ServiceException("Nilai mahasiswa untuk mata kuliah ini sudah diinput");
        }

        isiRelasi(nilai);
        hitungNilai(nilai);

        nilai.setId(existingNilai.getId());
        nilai.setNoTransaksi(existingNilai.getNoTransaksi());

        nilaiRepository.save(nilai);
    }

    // Menghapus data nilai berdasarkan ID
    public void deleteNilaiById(Long id) throws ServiceException {
        if (!nilaiRepository.existsById(id)) {
            throw new ServiceException("Nilai dengan ID " + id + " tidak ditemukan");
        }

        nilaiRepository.deleteById(id);
    }

    // Validasi relasi: mahasiswa, mata kuliah, dosen, dan KRS harus ada
    private void isiRelasi(NilaiEntity nilai) throws ServiceException {
        Mahasiswa existingMahasiswa = mahasiswaRepository.findById(nilai.getMahasiswa().getNim())
                .orElseThrow(() -> new ServiceException("Mahasiswa tidak ditemukan"));
        MataKuliah existingMataKuliah = mataKuliahRepository.findById(nilai.getMataKuliah().getKodeMataKuliah())
                .orElseThrow(() -> new ServiceException("Mata kuliah tidak ditemukan"));
        Dosen existingDosen = dosenRepository.findById(nilai.getDosen().getNidn())
                .orElseThrow(() -> new ServiceException("Dosen tidak ditemukan"));

        if (!krsRepository.existsByMahasiswa_NimAndMataKuliah_KodeMataKuliahAndTahunAkademik(
                existingMahasiswa.getNim(), existingMataKuliah.getKodeMataKuliah(), nilai.getTahunAkademik())) {
            throw new ServiceException("Mahasiswa belum mengambil mata kuliah ini di KRS tahun akademik "
                    + nilai.getTahunAkademik());
        }

        nilai.setMahasiswa(existingMahasiswa);
        nilai.setMataKuliah(existingMataKuliah);
        nilai.setDosen(existingDosen);
    }

    // Menghitung nilai akhir (2 angka di belakang koma) dan grade
    private void hitungNilai(NilaiEntity nilai) {
        double hasil = nilai.getNilaiTugas() * BOBOT_TUGAS
                + nilai.getNilaiUts() * BOBOT_UTS
                + nilai.getNilaiUas() * BOBOT_UAS;

        double nilaiAkhir = Math.round(hasil * 100) / 100.0;

        nilai.setNilaiAkhir(nilaiAkhir);
        nilai.setGrade(tentukanGrade(nilaiAkhir));
    }

    // Menentukan grade dari nilai akhir
    private String tentukanGrade(double nilaiAkhir) {
        if (nilaiAkhir >= 85) return "A";
        if (nilaiAkhir >= 80) return "A-";
        if (nilaiAkhir >= 75) return "B+";
        if (nilaiAkhir >= 70) return "B";
        if (nilaiAkhir >= 65) return "B-";
        if (nilaiAkhir >= 60) return "C";
        if (nilaiAkhir >= 45) return "D";
        return "E";
    }

    // Membuat nomor transaksi dari tanggal hari ini + angka acak
    private String buatNoTransaksi() {
        LocalDate today = LocalDate.now();
        String dateString = today.format(DateTimeFormatter.ofPattern("ddMMyyyy"));
        Random rand = new Random();

        String noTransaksi = dateString + String.valueOf(rand.nextInt(1000));

        // Kalau nomornya kebetulan sudah dipakai, acak lagi
        while (nilaiRepository.existsByNoTransaksi(noTransaksi)) {
            noTransaksi = dateString + String.valueOf(rand.nextInt(1000));
        }

        return noTransaksi;
    }

    // Validasi input tidak boleh kosong
    private void validateNilai(NilaiEntity nilai) throws ServiceException {
        if (nilai.getMahasiswa() == null || nilai.getMahasiswa().getNim() == null
                || nilai.getMahasiswa().getNim().isBlank()) {
            throw new ServiceException("Mahasiswa tidak boleh kosong");
        }

        if (nilai.getMataKuliah() == null || nilai.getMataKuliah().getKodeMataKuliah() == null
                || nilai.getMataKuliah().getKodeMataKuliah().isBlank()) {
            throw new ServiceException("Mata kuliah tidak boleh kosong");
        }

        if (nilai.getDosen() == null || nilai.getDosen().getNidn() == null
                || nilai.getDosen().getNidn().isBlank()) {
            throw new ServiceException("Dosen tidak boleh kosong");
        }

        if (nilai.getTahunAkademik() == null || !nilai.getTahunAkademik().matches("[0-9]{4}/[0-9]{4}")) {
            throw new ServiceException("Tahun akademik harus berformat seperti 2026/2027");
        }

        validateAngka("Nilai tugas", nilai.getNilaiTugas());
        validateAngka("Nilai UTS", nilai.getNilaiUts());
        validateAngka("Nilai UAS", nilai.getNilaiUas());
    }

    // Nilai wajib diisi dan harus di antara 0 sampai 100
    private void validateAngka(String nama, Double angka) throws ServiceException {
        if (angka == null || !(angka >= 0 && angka <= 100)) {
            throw new ServiceException(nama + " harus antara 0 sampai 100");
        }
    }
}
