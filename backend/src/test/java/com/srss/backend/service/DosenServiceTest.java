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
import com.srss.backend.exception.ServiceException;
import com.srss.backend.repository.DosenRepository;

@ExtendWith(MockitoExtension.class)
class DosenServiceTest {

    @Mock
    private DosenRepository dosenRepository;

    @InjectMocks
    private DosenService dosenService;

    private Dosen dosen;

    @BeforeEach
    void setUp() {
        dosen = new Dosen();
        dosen.setNidn("0123456789");
        dosen.setNama("Andi Saputra");
        dosen.setEmail("andi@kampus.ac.id");
        dosen.setNoTelepon("081234567890");
        dosen.setAlamat("Tangerang");
        dosen.setBidangKeahlian("Pemrograman Java");
    }

    // 1. Pengujian menampilkan semua dosen
    @Test
    void testGetAllDosen() {
        when(dosenRepository.findAll())
                .thenReturn(List.of(dosen));

        List<Dosen> result = dosenService.getAllDosen();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Andi Saputra", result.get(0).getNama());

        verify(dosenRepository).findAll();
    }

    // 2. Pengujian menyimpan dosen
    @Test
    void testSaveDosen() {
        dosenService.saveDosen(dosen);

        verify(dosenRepository).existsById("0123456789");
        verify(dosenRepository).save(dosen);
    }

    // 3. Pengujian mencari dosen berdasarkan NIDN
    @Test
    void testGetDosenByNidn() {
        when(dosenRepository.findById("0123456789"))
                .thenReturn(Optional.of(dosen));

        Dosen result = dosenService.getDosenByNidn("0123456789");

        assertNotNull(result);
        assertEquals("0123456789", result.getNidn());
        assertEquals("Andi Saputra", result.getNama());

        verify(dosenRepository).findById("0123456789");
    }

    // 4. Pengujian mengubah data dosen
    @Test
    void testUpdateDosen() {
        when(dosenRepository.findById("0123456789"))
                .thenReturn(Optional.of(dosen));

        Dosen updatedDosen = new Dosen();
        updatedDosen.setNidn("0123456789");
        updatedDosen.setNama("Andi Saputra Updated");
        updatedDosen.setEmail("andi.updated@kampus.ac.id");
        updatedDosen.setNoTelepon("081234567891");
        updatedDosen.setAlamat("Jakarta");
        updatedDosen.setBidangKeahlian("Database");

        dosenService.updateDosen("0123456789", updatedDosen);

        assertEquals("0123456789", updatedDosen.getNidn());
        assertEquals("Andi Saputra Updated", updatedDosen.getNama());

        verify(dosenRepository).findById("0123456789");
        verify(dosenRepository).save(updatedDosen);
    }

    // 5. Pengujian update dosen yang tidak ditemukan
    @Test
    void testUpdateDosenNotFound() {
        when(dosenRepository.findById("9999999999"))
                .thenReturn(Optional.empty());

        ServiceException exception = assertThrows(
                ServiceException.class,
                () -> dosenService.updateDosen(
                        "9999999999", dosen)
        );

        assertEquals(
                "Dosen dengan NIDN 9999999999 tidak ditemukan",
                exception.getMessage()
        );

        verify(dosenRepository).findById("9999999999");
        verify(dosenRepository, never()).save(any());
    }

    // 6. Pengujian menghapus dosen
    @Test
    void testDeleteDosenByNidn() {
        when(dosenRepository.existsById("0123456789"))
                .thenReturn(true);

        dosenService.deleteDosenByNidn("0123456789");

        verify(dosenRepository).existsById("0123456789");
        verify(dosenRepository).deleteById("0123456789");
    }

    // 7. Pengujian menghapus dosen yang tidak ditemukan
    @Test
    void testDeleteDosenNotFound() {
        when(dosenRepository.existsById("9999999999"))
                .thenReturn(false);

        ServiceException exception = assertThrows(
                ServiceException.class,
                () -> dosenService.deleteDosenByNidn("9999999999")
        );

        assertEquals(
                "Dosen dengan NIDN 9999999999 tidak ditemukan",
                exception.getMessage()
        );

        verify(dosenRepository).existsById("9999999999");
        verify(dosenRepository, never()).deleteById(anyString());
    }

    // 8. Pengujian data dosen tidak lengkap
    @Test
    void testSaveDosenInvalidData() {
        Dosen invalidDosen = new Dosen();
        invalidDosen.setNidn("0123456780");
        invalidDosen.setNama("Budi");

        ServiceException exception = assertThrows(
                ServiceException.class,
                () -> dosenService.saveDosen(invalidDosen)
        );

        assertEquals(
                "Email tidak boleh kosong",
                exception.getMessage()
        );

        verify(dosenRepository, never()).save(any());
    }
}
