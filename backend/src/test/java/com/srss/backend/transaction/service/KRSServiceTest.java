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

import com.srss.backend.entity.Mahasiswa;
import com.srss.backend.entity.MataKuliah;
import com.srss.backend.exception.ServiceException;
import com.srss.backend.repository.MahasiswaRepository;
import com.srss.backend.repository.MataKuliahRepository;
import com.srss.backend.transaction.entity.KRSEntity;
import com.srss.backend.transaction.repository.KRSRepository;
import com.srss.backend.transaction.repository.NilaiRepository;

@ExtendWith(MockitoExtension.class)
class KRSServiceTest {

    @Mock
    private KRSRepository krsRepository;

    @Mock
    private NilaiRepository nilaiRepository;

    @Mock
    private MahasiswaRepository mahasiswaRepository;

    @Mock
    private MataKuliahRepository mataKuliahRepository;

    @InjectMocks
    private KRSService krsService;

    private Mahasiswa mahasiswa;
    private MataKuliah mataKuliah;

    @BeforeEach
    void setUp() {
        mahasiswa = new Mahasiswa();
        mahasiswa.setNim("2411500001");

        mataKuliah = new MataKuliah();
        mataKuliah.setKodeMataKuliah("MK101");
    }

    private KRSEntity buatKRS(Integer semester, String tahunAkademik) {
        KRSEntity krs = new KRSEntity();
        krs.setMahasiswa(mahasiswa);
        krs.setMataKuliah(mataKuliah);
        krs.setSemester(semester);
        krs.setTahunAkademik(tahunAkademik);
        return krs;
    }

    private void masterDitemukan() {
        when(mahasiswaRepository.findById("2411500001"))
                .thenReturn(Optional.of(mahasiswa));
        when(mataKuliahRepository.findById("MK101"))
                .thenReturn(Optional.of(mataKuliah));
    }

    // 1. Nomor transaksi dibuat otomatis dari tanggal + angka acak
    @Test
    void testSaveKRS() {
        masterDitemukan();

        KRSEntity krs = buatKRS(5, "2026/2027");
        String tanggal = LocalDate.now()
                .format(DateTimeFormatter.ofPattern("ddMMyyyy"));

        krsService.saveKRS(krs);

        assertTrue(krs.getNoTransaksi().matches(tanggal + "[0-9]{1,3}"));
        verify(krsRepository).save(krs);
    }

    // 2. KRS yang sama tidak boleh diinput dua kali
    @Test
    void testSaveKRSDuplikat() {
        masterDitemukan();

        when(krsRepository
                .existsByMahasiswa_NimAndMataKuliah_KodeMataKuliahAndTahunAkademik(
                        "2411500001", "MK101", "2026/2027"))
                .thenReturn(true);

        ServiceException exception = assertThrows(
                ServiceException.class,
                () -> krsService.saveKRS(buatKRS(5, "2026/2027"))
        );

        assertEquals(
                "Mahasiswa sudah mengambil mata kuliah ini "
                + "di tahun akademik 2026/2027",
                exception.getMessage()
        );

        verify(krsRepository, never()).save(any());
    }

    // 3. Mahasiswa harus ada di data master
    @Test
    void testSaveKRSMahasiswaNotFound() {
        when(mahasiswaRepository.findById("2411500001"))
                .thenReturn(Optional.empty());

        ServiceException exception = assertThrows(
                ServiceException.class,
                () -> krsService.saveKRS(buatKRS(5, "2026/2027"))
        );

        assertEquals("Mahasiswa tidak ditemukan", exception.getMessage());
        verify(krsRepository, never()).save(any());
    }

    // 4. Format tahun akademik harus benar
    @Test
    void testSaveKRSTahunAkademikSalah() {
        ServiceException exception = assertThrows(
                ServiceException.class,
                () -> krsService.saveKRS(buatKRS(5, "2026"))
        );

        assertEquals(
                "Tahun akademik harus berformat seperti 2026/2027",
                exception.getMessage()
        );
    }

    // 5. ID dan nomor transaksi lama tetap dipakai saat diubah
    @Test
    void testUpdateKRS() {
        masterDitemukan();

        KRSEntity existingKRS = buatKRS(5, "2026/2027");
        existingKRS.setId(1L);
        existingKRS.setNoTransaksi("18122026101");

        when(krsRepository.findById(1L))
                .thenReturn(Optional.of(existingKRS));

        KRSEntity krsBaru = buatKRS(6, "2026/2027");
        krsService.updateKRS(1L, krsBaru);

        assertEquals(1L, krsBaru.getId());
        assertEquals("18122026101", krsBaru.getNoTransaksi());
        assertEquals(6, krsBaru.getSemester());
        verify(krsRepository).save(krsBaru);
    }

    // 6. Relasi tidak boleh diubah kalau nilainya sudah ada
    @Test
    void testUpdateKRSSudahAdaNilai() {
        masterDitemukan();

        KRSEntity existingKRS = buatKRS(5, "2026/2027");
        existingKRS.setId(1L);

        when(krsRepository.findById(1L))
                .thenReturn(Optional.of(existingKRS));
        when(nilaiRepository
                .existsByMahasiswa_NimAndMataKuliah_KodeMataKuliahAndTahunAkademik(
                        "2411500001", "MK101", "2026/2027"))
                .thenReturn(true);

        assertThrows(
                ServiceException.class,
                () -> krsService.updateKRS(1L, buatKRS(5, "2027/2028"))
        );

        verify(krsRepository, never()).save(any());
    }

    // 7. KRS tidak boleh dihapus kalau nilainya sudah ada
    @Test
    void testDeleteKRSSudahAdaNilai() {
        KRSEntity existingKRS = buatKRS(5, "2026/2027");

        when(krsRepository.findById(1L))
                .thenReturn(Optional.of(existingKRS));
        when(nilaiRepository
                .existsByMahasiswa_NimAndMataKuliah_KodeMataKuliahAndTahunAkademik(
                        "2411500001", "MK101", "2026/2027"))
                .thenReturn(true);

        ServiceException exception = assertThrows(
                ServiceException.class,
                () -> krsService.deleteKRSById(1L)
        );

        assertEquals(
                "KRS tidak bisa dihapus karena nilainya sudah diinput",
                exception.getMessage()
        );

        verify(krsRepository, never()).deleteById(any());
    }

    // 8. KRS tanpa nilai boleh dihapus
    @Test
    void testDeleteKRS() {
        KRSEntity existingKRS = buatKRS(5, "2026/2027");

        when(krsRepository.findById(1L))
                .thenReturn(Optional.of(existingKRS));

        krsService.deleteKRSById(1L);

        verify(krsRepository).deleteById(1L);
    }
}
