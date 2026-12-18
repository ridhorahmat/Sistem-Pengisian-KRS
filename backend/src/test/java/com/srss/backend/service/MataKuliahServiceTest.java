package com.srss.backend.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.srss.backend.entity.Dosen;
import com.srss.backend.entity.MataKuliah;
import com.srss.backend.exception.ServiceException;
import com.srss.backend.repository.DosenRepository;
import com.srss.backend.repository.MataKuliahRepository;

@ExtendWith(MockitoExtension.class)
class MataKuliahServiceTest {

    @Mock
    private MataKuliahRepository mataKuliahRepository;

    @Mock
    private DosenRepository dosenRepository;

    @InjectMocks
    private MataKuliahService mataKuliahService;

    private MataKuliah mataKuliah;
    private Dosen dosen;

    @BeforeEach
    void setUp() {
        mataKuliah = new MataKuliah();
        mataKuliah.setKodeMataKuliah("IF101");
        mataKuliah.setNamaMataKuliah("Pemrograman Java");
        mataKuliah.setSks(3);
        mataKuliah.setSemester(3);
        mataKuliah.setProgramStudi("Teknik Informatika");
        mataKuliah.setDeskripsi("Mempelajari pemrograman Java");

        dosen = new Dosen();
        dosen.setNidn("0301018001");
        mataKuliah.setDosen(dosen);
    }

    // 1. Pengujian menampilkan semua mata kuliah
    @Test
    void testGetAllMataKuliah() {
        when(mataKuliahRepository.findAll())
                .thenReturn(List.of(mataKuliah));

        List<MataKuliah> result =
                mataKuliahService.getAllMataKuliah();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(
                "Pemrograman Java",
                result.get(0).getNamaMataKuliah()
        );

        verify(mataKuliahRepository).findAll();
    }

    // 2. Pengujian menyimpan mata kuliah
    @Test
    void testSaveMataKuliah() {
        when(dosenRepository.findById("0301018001"))
                .thenReturn(Optional.of(dosen));

        mataKuliahService.saveMataKuliah(mataKuliah);

        verify(mataKuliahRepository).existsById("IF101");
        verify(mataKuliahRepository).save(mataKuliah);
    }

    // 3. Pengujian mencari mata kuliah berdasarkan kode
    @Test
    void testGetMataKuliahByKode() {
        when(mataKuliahRepository.findById("IF101"))
                .thenReturn(Optional.of(mataKuliah));

        MataKuliah result =
                mataKuliahService.getMataKuliahByKode("IF101");

        assertNotNull(result);
        assertEquals("IF101", result.getKodeMataKuliah());
        assertEquals("Pemrograman Java", result.getNamaMataKuliah());

        verify(mataKuliahRepository).findById("IF101");
    }

    // 4. Pengujian mengubah mata kuliah
    @Test
    void testUpdateMataKuliah() {
        when(mataKuliahRepository.findById("IF101"))
                .thenReturn(Optional.of(mataKuliah));

        MataKuliah updatedMataKuliah = new MataKuliah();
        updatedMataKuliah.setKodeMataKuliah("IF101");
        updatedMataKuliah.setNamaMataKuliah("Pemrograman Java Lanjut");
        updatedMataKuliah.setSks(4);
        updatedMataKuliah.setSemester(4);
        updatedMataKuliah.setProgramStudi("Teknik Informatika");
        updatedMataKuliah.setDeskripsi(
                "Mempelajari pemrograman Java tingkat lanjut"
        );
        updatedMataKuliah.setDosen(dosen);

        when(dosenRepository.findById("0301018001"))
                .thenReturn(Optional.of(dosen));

        mataKuliahService.updateMataKuliah(
                "IF101", updatedMataKuliah
        );

        assertEquals("IF101", updatedMataKuliah.getKodeMataKuliah());
        assertEquals(
                "Pemrograman Java Lanjut",
                updatedMataKuliah.getNamaMataKuliah()
        );

        verify(mataKuliahRepository).findById("IF101");
        verify(mataKuliahRepository).save(updatedMataKuliah);
    }

    // 5. Pengujian update mata kuliah yang tidak ditemukan
    @Test
    void testUpdateMataKuliahNotFound() {
        when(mataKuliahRepository.findById("XX999"))
                .thenReturn(Optional.empty());

        ServiceException exception = assertThrows(
                ServiceException.class,
                () -> mataKuliahService.updateMataKuliah(
                        "XX999", mataKuliah
                )
        );

        assertEquals(
                "Mata kuliah dengan kode XX999 tidak ditemukan",
                exception.getMessage()
        );

        verify(mataKuliahRepository).findById("XX999");
        verify(mataKuliahRepository, never()).save(any());
    }

    // 6. Pengujian menghapus mata kuliah
    @Test
    void testDeleteMataKuliahByKode() {
        when(mataKuliahRepository.existsById("IF101"))
                .thenReturn(true);

        mataKuliahService.deleteMataKuliahByKode("IF101");

        verify(mataKuliahRepository).existsById("IF101");
        verify(mataKuliahRepository).deleteById("IF101");
    }

    // 7. Pengujian menghapus mata kuliah yang tidak ditemukan
    @Test
    void testDeleteMataKuliahNotFound() {
        when(mataKuliahRepository.existsById("XX999"))
                .thenReturn(false);

        ServiceException exception = assertThrows(
                ServiceException.class,
                () -> mataKuliahService.deleteMataKuliahByKode("XX999")
        );

        assertEquals(
                "Mata kuliah dengan kode XX999 tidak ditemukan",
                exception.getMessage()
        );

        verify(mataKuliahRepository).existsById("XX999");
        verify(mataKuliahRepository, never()).deleteById(anyString());
    }

    // 8. Pengujian data mata kuliah tidak valid
    @Test
    void testSaveMataKuliahInvalidData() {
        MataKuliah invalidMataKuliah = new MataKuliah();
        invalidMataKuliah.setKodeMataKuliah("IF102");
        invalidMataKuliah.setNamaMataKuliah("Algoritma");

        ServiceException exception = assertThrows(
                ServiceException.class,
                () -> mataKuliahService.saveMataKuliah(invalidMataKuliah)
        );

        assertEquals(
                "SKS harus antara 1 sampai 6",
                exception.getMessage()
        );

        verify(mataKuliahRepository, never()).save(any());
    }

    // 9. Pengujian dosen pengampu yang tidak ada di data master
    @Test
    void testSaveMataKuliahDosenNotFound() {
        when(dosenRepository.findById("0301018001"))
                .thenReturn(Optional.empty());

        ServiceException exception = assertThrows(
                ServiceException.class,
                () -> mataKuliahService.saveMataKuliah(mataKuliah)
        );

        assertEquals("Dosen tidak ditemukan", exception.getMessage());

        verify(mataKuliahRepository, never()).save(any());
    }
}
