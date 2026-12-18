package com.srss.backend.transaction.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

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

@ExtendWith(MockitoExtension.class)
class NilaiServiceTest {

    @Mock
    private NilaiRepository nilaiRepository;

    @Mock
    private KRSRepository krsRepository;

    @Mock
    private MahasiswaRepository mahasiswaRepository;

    @Mock
    private MataKuliahRepository mataKuliahRepository;

    @Mock
    private DosenRepository dosenRepository;

    @InjectMocks
    private NilaiService nilaiService;

    private Mahasiswa mahasiswa;
    private MataKuliah mataKuliah;
    private Dosen dosen;

    @BeforeEach
    void setUp() {
        mahasiswa = new Mahasiswa();
        mahasiswa.setNim("2411500001");

        mataKuliah = new MataKuliah();
        mataKuliah.setKodeMataKuliah("MK101");

        dosen = new Dosen();
        dosen.setNidn("0301018001");
    }

    private NilaiEntity buatNilai(Double tugas, Double uts, Double uas) {
        NilaiEntity nilai = new NilaiEntity();
        nilai.setMahasiswa(mahasiswa);
        nilai.setMataKuliah(mataKuliah);
        nilai.setDosen(dosen);
        nilai.setTahunAkademik("2026/2027");
        nilai.setNilaiTugas(tugas);
        nilai.setNilaiUts(uts);
        nilai.setNilaiUas(uas);
        return nilai;
    }

    private void masterDitemukan(boolean sudahAmbilKRS) {
        when(mahasiswaRepository.findById("2411500001"))
                .thenReturn(Optional.of(mahasiswa));
        when(mataKuliahRepository.findById("MK101"))
                .thenReturn(Optional.of(mataKuliah));
        when(dosenRepository.findById("0301018001"))
                .thenReturn(Optional.of(dosen));
        when(krsRepository
                .existsByMahasiswa_NimAndMataKuliah_KodeMataKuliahAndTahunAkademik(
                        "2411500001", "MK101", "2026/2027"))
                .thenReturn(sudahAmbilKRS);
    }

    // Menyimpan nilai lewat service, lalu mengembalikan hasil hitungannya
    private NilaiEntity hitung(double tugas, double uts, double uas) {
        NilaiEntity nilai = buatNilai(tugas, uts, uas);
        nilaiService.saveNilai(nilai);
        return nilai;
    }

    // 1. Nomor transaksi, nilai akhir, dan grade diisi otomatis
    @Test
    void testSaveNilai() {
        masterDitemukan(true);

        NilaiEntity nilai = buatNilai(80.0, 75.0, 90.0);
        String tanggal = LocalDate.now()
                .format(DateTimeFormatter.ofPattern("ddMMyyyy"));

        nilaiService.saveNilai(nilai);

        assertTrue(nilai.getNoTransaksi().matches(tanggal + "[0-9]{1,3}"));
        assertEquals(82.5, nilai.getNilaiAkhir(), 0.001);
        assertEquals("A-", nilai.getGrade());
        verify(nilaiRepository).save(nilai);
    }

    // 2. Batas bawah setiap grade
    @Test
    void testGrade() {
        masterDitemukan(true);

        assertEquals("A", hitung(85, 85, 85).getGrade());
        assertEquals("A-", hitung(80, 80, 80).getGrade());
        assertEquals("B+", hitung(75, 75, 75).getGrade());
        assertEquals("B", hitung(70, 70, 70).getGrade());
        assertEquals("B-", hitung(65, 65, 65).getGrade());
        assertEquals("C", hitung(60, 60, 60).getGrade());
        assertEquals("D", hitung(45, 45, 45).getGrade());
        assertEquals("E", hitung(44.99, 44.99, 44.99).getGrade());
    }

    // 3. Mahasiswa harus sudah mengambil mata kuliahnya di KRS
    @Test
    void testSaveNilaiBelumAmbilKRS() {
        masterDitemukan(false);

        ServiceException exception = assertThrows(
                ServiceException.class,
                () -> nilaiService.saveNilai(buatNilai(80.0, 75.0, 90.0))
        );

        assertEquals(
                "Mahasiswa belum mengambil mata kuliah ini di KRS "
                + "tahun akademik 2026/2027",
                exception.getMessage()
        );

        verify(nilaiRepository, never()).save(any());
    }

    // 4. Nilai yang sama tidak boleh diinput dua kali
    @Test
    void testSaveNilaiDuplikat() {
        when(nilaiRepository
                .existsByMahasiswa_NimAndMataKuliah_KodeMataKuliahAndTahunAkademik(
                        "2411500001", "MK101", "2026/2027"))
                .thenReturn(true);

        assertThrows(
                ServiceException.class,
                () -> nilaiService.saveNilai(buatNilai(80.0, 75.0, 90.0))
        );

        verify(nilaiRepository, never()).save(any());
    }

    // 5. Nilai harus di antara 0 sampai 100
    @Test
    void testSaveNilaiDiLuarBatas() {
        ServiceException exception = assertThrows(
                ServiceException.class,
                () -> nilaiService.saveNilai(buatNilai(80.0, 101.0, 90.0))
        );

        assertEquals(
                "Nilai UTS harus antara 0 sampai 100",
                exception.getMessage()
        );

        assertThrows(
                ServiceException.class,
                () -> nilaiService.saveNilai(buatNilai(null, 75.0, 90.0))
        );
    }

    // 6. Menghapus nilai
    @Test
    void testDeleteNilai() {
        when(nilaiRepository.existsById(1L)).thenReturn(true);

        nilaiService.deleteNilaiById(1L);

        verify(nilaiRepository).deleteById(1L);
    }

    // 7. Menghapus nilai yang tidak ada
    @Test
    void testDeleteNilaiNotFound() {
        when(nilaiRepository.existsById(99L)).thenReturn(false);

        ServiceException exception = assertThrows(
                ServiceException.class,
                () -> nilaiService.deleteNilaiById(99L)
        );

        assertEquals(
                "Nilai dengan ID 99 tidak ditemukan",
                exception.getMessage()
        );
        verify(nilaiRepository, never()).deleteById(any());
    }
}
