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

import com.srss.backend.base.model.DosenResponse;
import com.srss.backend.base.model.Status;
import com.srss.backend.entity.Dosen;
import com.srss.backend.exception.ServiceException;
import com.srss.backend.service.DosenService;

@ExtendWith(MockitoExtension.class)
class DosenControllerTest {

    @Mock
    private DosenService dosenService;

    @InjectMocks
    private DosenController dosenController;

    // 1. Pengujian menampilkan semua data dosen
    @Test
    void testGetAllDosen() {
        Dosen dosen = new Dosen();
        dosen.setNidn("0123456789");
        dosen.setNama("Andi Saputra");
        dosen.setEmail("andi@kampus.ac.id");
        dosen.setNoTelepon("081234567890");
        dosen.setAlamat("Tangerang");
        dosen.setBidangKeahlian("Pemrograman Java");

        when(dosenService.getAllDosen())
                .thenReturn(List.of(dosen));

        ResponseEntity<DosenResponse> response =
                dosenController.getAllDosen();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(
                200,
                response.getBody().getStatus().getResponseCode()
        );
        assertEquals(
                1,
                response.getBody().getDosenList().size()
        );

        verify(dosenService).getAllDosen();
    }

    // 2. Pengujian menambahkan data dosen
    @Test
    void testAddDosen() {
        Dosen dosen = new Dosen();
        dosen.setNidn("0123456789");
        dosen.setNama("Andi Saputra");
        dosen.setEmail("andi@kampus.ac.id");
        dosen.setNoTelepon("081234567890");
        dosen.setAlamat("Tangerang");
        dosen.setBidangKeahlian("Pemrograman Java");

        doNothing().when(dosenService).saveDosen(dosen);

        ResponseEntity<Status> response =
                dosenController.addDosen(dosen);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(200, response.getBody().getResponseCode());
        assertEquals(
                "Success",
                response.getBody().getResponseMessage()
        );

        verify(dosenService).saveDosen(dosen);
    }

    // 3. Pengujian error ketika data dosen tidak valid
    @Test
    void testAddDosenInvalidData() {
        Dosen dosen = new Dosen();
        dosen.setNidn("0123456780");

        doThrow(new ServiceException("Nama dosen tidak boleh kosong"))
                .when(dosenService)
                .saveDosen(dosen);

        ResponseEntity<Status> response =
                dosenController.addDosen(dosen);

        assertEquals(
                HttpStatus.BAD_REQUEST,
                response.getStatusCode()
        );
        assertNotNull(response.getBody());
        assertEquals(400, response.getBody().getResponseCode());
        assertEquals(
                "Nama dosen tidak boleh kosong",
                response.getBody().getResponseMessage()
        );

        verify(dosenService).saveDosen(dosen);
    }
}
