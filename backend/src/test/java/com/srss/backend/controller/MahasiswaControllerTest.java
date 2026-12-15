package com.srss.backend.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.srss.backend.base.model.MahasiswaResponse;
import com.srss.backend.base.model.Status;
import com.srss.backend.entity.Mahasiswa;
import com.srss.backend.exception.ServiceException;
import com.srss.backend.service.MahasiswaService;

@ExtendWith(MockitoExtension.class)
class MahasiswaControllerTest {

    @Mock
    private MahasiswaService mahasiswaService;

    @InjectMocks
    private MahasiswaController mahasiswaController;

    // 1. Pengujian menampilkan semua data mahasiswa
    @Test
    void testGetAllMahasiswa() {
        Mahasiswa mahasiswa = new Mahasiswa();
        mahasiswa.setNim("2411510299");
        mahasiswa.setNama("Budi");
        mahasiswa.setJurusan("Teknik Informatika");
        mahasiswa.setJenisKelamin("Laki-laki");
        mahasiswa.setAlamat("Tangerang");

        when(mahasiswaService.getAllMahasiswa())
                .thenReturn(List.of(mahasiswa));

        ResponseEntity<MahasiswaResponse> response =
                mahasiswaController.getAllMahasiswa();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(200, response.getBody().getStatus().getResponseCode());
        assertEquals(
                1,
                response.getBody().getMahasiswaList().size()
        );

        verify(mahasiswaService).getAllMahasiswa();
    }

    // 2. Pengujian menambahkan data mahasiswa
    @Test
    void testAddMahasiswa() {
        Mahasiswa mahasiswa = new Mahasiswa();
        mahasiswa.setNim("2411510299");
        mahasiswa.setNama("Budi");
        mahasiswa.setJurusan("Teknik Informatika");
        mahasiswa.setJenisKelamin("Laki-laki");
        mahasiswa.setAlamat("Tangerang");

        doNothing().when(mahasiswaService).saveMahasiswa(mahasiswa);

        ResponseEntity<Status> response =
                mahasiswaController.addMahasiswa(mahasiswa);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(200, response.getBody().getResponseCode());
        assertEquals("Success", response.getBody().getResponseMessage());

        verify(mahasiswaService).saveMahasiswa(mahasiswa);
    }

    // 3. Pengujian error ketika data mahasiswa tidak valid
    @Test
    void testAddMahasiswaInvalidData() {
        Mahasiswa mahasiswa = new Mahasiswa();
        mahasiswa.setNim("2411510300");

        doThrow(new ServiceException("Jurusan tidak boleh kosong"))
                .when(mahasiswaService)
                .saveMahasiswa(mahasiswa);

        ResponseEntity<Status> response =
                mahasiswaController.addMahasiswa(mahasiswa);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(400, response.getBody().getResponseCode());
        assertEquals(
                "Jurusan tidak boleh kosong",
                response.getBody().getResponseMessage()
        );

        verify(mahasiswaService).saveMahasiswa(mahasiswa);
    }
}

