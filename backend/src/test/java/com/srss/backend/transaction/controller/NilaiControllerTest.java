package com.srss.backend.transaction.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.srss.backend.base.model.Status;
import com.srss.backend.exception.ServiceException;
import com.srss.backend.transaction.entity.NilaiEntity;
import com.srss.backend.transaction.model.NilaiResponse;
import com.srss.backend.transaction.service.NilaiService;

@ExtendWith(MockitoExtension.class)
public class NilaiControllerTest {

    @Mock
    private NilaiService nilaiService;

    @InjectMocks
    private NilaiController nilaiController;

    private NilaiEntity sampleNilai;

    @BeforeEach
    void setUp() {
        sampleNilai = new NilaiEntity();
        sampleNilai.setId(1L);
        sampleNilai.setTahunAkademik("2026/2027");
    }

    @Test
    void testGetAllNilai() {
        List<NilaiEntity> data = Arrays.asList(sampleNilai);
        when(nilaiService.getAllNilai()).thenReturn(data);

        ResponseEntity<?> response = (ResponseEntity<?>) nilaiController.getAllNilai();
        NilaiResponse nilaiResponse = (NilaiResponse) response.getBody();

        assertNotNull(nilaiResponse);
        assertEquals(1, nilaiResponse.getNilai().size());
        assertEquals("2026/2027", nilaiResponse.getNilai().get(0).getTahunAkademik());
    }

    @Test
    void testAddNilai() {
        doNothing().when(nilaiService).saveNilai(any(NilaiEntity.class));

        ResponseEntity<?> response = (ResponseEntity<?>) nilaiController.addNilai(sampleNilai);
        Status status = (Status) response.getBody();

        assertNotNull(status);
        assertEquals("Success", status.getResponseMessage());
    }

    @Test
    void testUpdateNilai() {
        doNothing().when(nilaiService).updateNilai(eq(1L), any(NilaiEntity.class));

        ResponseEntity<?> response = (ResponseEntity<?>) nilaiController.updateNilai(1L, sampleNilai);
        Status status = (Status) response.getBody();

        assertNotNull(status);
        assertEquals("Success", status.getResponseMessage());
    }

    @Test
    void testDeleteNilaiById() {
        doNothing().when(nilaiService).deleteNilaiById(1L);

        ResponseEntity<?> response = (ResponseEntity<?>) nilaiController.deleteNilaiById(1L);
        Status status = (Status) response.getBody();

        assertNotNull(status);
        assertEquals("Success", status.getResponseMessage());
    }

    @Test
    void testGetNilaiByIdNotFound() {
        when(nilaiService.getNilaiById(99L))
                .thenThrow(new ServiceException("Nilai dengan ID 99 tidak ditemukan"));

        ResponseEntity<?> response = (ResponseEntity<?>) nilaiController.getNilaiById(99L);
        NilaiResponse nilaiResponse = (NilaiResponse) response.getBody();

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(400, nilaiResponse.getStatus().getResponseCode());
        assertEquals("Nilai dengan ID 99 tidak ditemukan", nilaiResponse.getStatus().getResponseMessage());
    }
}
