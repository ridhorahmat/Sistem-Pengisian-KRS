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

import com.srss.backend.entity.Mahasiswa;
import com.srss.backend.exception.ServiceException;
import com.srss.backend.repository.MahasiswaRepository;

@ExtendWith(MockitoExtension.class)
class MahasiswaServiceTest {

    @Mock
    private MahasiswaRepository mahasiswaRepository;

    @InjectMocks
    private MahasiswaService mahasiswaService;

    private Mahasiswa mahasiswa;

    @BeforeEach
    void setUp() {
        mahasiswa = new Mahasiswa();
        mahasiswa.setNim("2411510299");
        mahasiswa.setNama("Budi");
        mahasiswa.setJurusan("Teknik Informatika");
        mahasiswa.setJenisKelamin("Laki-laki");
        mahasiswa.setAlamat("Tangerang");
    }

    // 1. Pengujian menampilkan semua mahasiswa
    @Test
    void testGetAllMahasiswa() {
        when(mahasiswaRepository.findAll())
                .thenReturn(List.of(mahasiswa));

        List<Mahasiswa> result =
                mahasiswaService.getAllMahasiswa();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Budi", result.get(0).getNama());

        verify(mahasiswaRepository).findAll();
    }

    // 2. Pengujian menyimpan mahasiswa
    @Test
    void testSaveMahasiswa() {
        mahasiswaService.saveMahasiswa(mahasiswa);

        verify(mahasiswaRepository).existsById("2411510299");
        verify(mahasiswaRepository).save(mahasiswa);
    }

    // 3. Pengujian mencari mahasiswa berdasarkan NIM
    @Test
    void testGetMahasiswaByNim() {
        when(mahasiswaRepository.findById("2411510299"))
                .thenReturn(Optional.of(mahasiswa));

        Mahasiswa result =
                mahasiswaService.getMahasiswaByNim("2411510299");

        assertNotNull(result);
        assertEquals("2411510299", result.getNim());
        assertEquals("Budi", result.getNama());

        verify(mahasiswaRepository).findById("2411510299");
    }

    // 4. Pengujian mengubah data mahasiswa
    @Test
    void testUpdateMahasiswa() {
        when(mahasiswaRepository.findById("2411510299"))
                .thenReturn(Optional.of(mahasiswa));

        Mahasiswa updatedMahasiswa = new Mahasiswa();
        updatedMahasiswa.setNim("2411510299");
        updatedMahasiswa.setNama("Budi Santoso");
        updatedMahasiswa.setJurusan("Teknik Informatika");
        updatedMahasiswa.setJenisKelamin("Laki-laki");
        updatedMahasiswa.setAlamat("Jakarta");

        mahasiswaService.updateMahasiswa(
                "2411510299", updatedMahasiswa);

        assertEquals("2411510299", updatedMahasiswa.getNim());
        assertEquals("Budi Santoso", updatedMahasiswa.getNama());
        assertEquals("Teknik Informatika", updatedMahasiswa.getJurusan());
        assertEquals("Laki-laki", updatedMahasiswa.getJenisKelamin());
        assertEquals("Jakarta", updatedMahasiswa.getAlamat());

        verify(mahasiswaRepository).findById("2411510299");
        verify(mahasiswaRepository).save(updatedMahasiswa);
    }

    // 5. Pengujian update mahasiswa yang tidak ditemukan
    @Test
    void testUpdateMahasiswaNotFound() {
        when(mahasiswaRepository.findById("999999"))
                .thenReturn(Optional.empty());

        ServiceException exception = assertThrows(
                ServiceException.class,
                () -> mahasiswaService.updateMahasiswa(
                        "999999", mahasiswa)
        );

        assertEquals(
                "Mahasiswa dengan NIM 999999 tidak ditemukan",
                exception.getMessage()
        );

        verify(mahasiswaRepository).findById("999999");
        verify(mahasiswaRepository, never()).save(any());
    }

    // 6. Pengujian menghapus mahasiswa
    @Test
    void testDeleteMahasiswaByNim() {
        when(mahasiswaRepository.existsById("2411510299"))
                .thenReturn(true);

        mahasiswaService.deleteMahasiswaByNim("2411510299");

        verify(mahasiswaRepository).existsById("2411510299");
        verify(mahasiswaRepository).deleteById("2411510299");
    }

    // 7. Pengujian menghapus mahasiswa yang tidak ditemukan
    @Test
    void testDeleteMahasiswaNotFound() {
        when(mahasiswaRepository.existsById("999999"))
                .thenReturn(false);

        ServiceException exception = assertThrows(
                ServiceException.class,
                () -> mahasiswaService.deleteMahasiswaByNim("999999")
        );

        assertEquals(
                "Mahasiswa dengan NIM 999999 tidak ditemukan",
                exception.getMessage()
        );

        verify(mahasiswaRepository).existsById("999999");
        verify(mahasiswaRepository, never()).deleteById(anyString());
    }

    // 8. Pengujian data mahasiswa tidak lengkap
    @Test
    void testSaveMahasiswaInvalidData() {
        Mahasiswa invalidMahasiswa = new Mahasiswa();
        invalidMahasiswa.setNim("2411510300");
        invalidMahasiswa.setNama("Andi");

        ServiceException exception = assertThrows(
                ServiceException.class,
                () -> mahasiswaService.saveMahasiswa(invalidMahasiswa)
        );

        assertEquals(
                "Jurusan tidak boleh kosong",
                exception.getMessage()
        );

        verify(mahasiswaRepository, never()).save(any());
    }
}
