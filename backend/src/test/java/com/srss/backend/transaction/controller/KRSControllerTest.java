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
import com.srss.backend.transaction.entity.KRSEntity;
import com.srss.backend.transaction.model.KRSResponse;
import com.srss.backend.transaction.service.KRSService;

@ExtendWith(MockitoExtension.class)
public class KRSControllerTest {

    @Mock
    private KRSService krsService;

    @InjectMocks
    private KRSController krsController;

    private KRSEntity sampleKRS;

    @BeforeEach
    void setUp() {
        sampleKRS = new KRSEntity();
        sampleKRS.setId(1L);
        sampleKRS.setTahunAkademik("2026/2027");
    }

    @Test
    void testGetAllKRS() {
        List<KRSEntity> data = Arrays.asList(sampleKRS);
        when(krsService.getAllKRS()).thenReturn(data);

        ResponseEntity<?> response = (ResponseEntity<?>) krsController.getAllKRS();
        KRSResponse krsResponse = (KRSResponse) response.getBody();

        assertNotNull(krsResponse);
        assertEquals(1, krsResponse.getKrs().size());
        assertEquals("2026/2027", krsResponse.getKrs().get(0).getTahunAkademik());
    }

    @Test
    void testAddKRS() {
        doNothing().when(krsService).saveKRS(any(KRSEntity.class));

        ResponseEntity<?> response = (ResponseEntity<?>) krsController.addKRS(sampleKRS);
        Status status = (Status) response.getBody();

        assertNotNull(status);
        assertEquals("Success", status.getResponseMessage());
    }

    @Test
    void testUpdateKRS() {
        doNothing().when(krsService).updateKRS(eq(1L), any(KRSEntity.class));

        ResponseEntity<?> response = (ResponseEntity<?>) krsController.updateKRS(1L, sampleKRS);
        Status status = (Status) response.getBody();

        assertNotNull(status);
        assertEquals("Success", status.getResponseMessage());
    }

    @Test
    void testDeleteKRSById() {
        doNothing().when(krsService).deleteKRSById(1L);

        ResponseEntity<?> response = (ResponseEntity<?>) krsController.deleteKRSById(1L);
        Status status = (Status) response.getBody();

        assertNotNull(status);
        assertEquals("Success", status.getResponseMessage());
    }

    @Test
    void testGetKRSByIdNotFound() {
        when(krsService.getKRSById(99L))
                .thenThrow(new ServiceException("KRS dengan ID 99 tidak ditemukan"));

        ResponseEntity<?> response = (ResponseEntity<?>) krsController.getKRSById(99L);
        KRSResponse krsResponse = (KRSResponse) response.getBody();

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(400, krsResponse.getStatus().getResponseCode());
        assertEquals("KRS dengan ID 99 tidak ditemukan", krsResponse.getStatus().getResponseMessage());
    }
}
