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

import com.srss.backend.base.model.MataKuliahResponse;
import com.srss.backend.base.model.Status;
import com.srss.backend.entity.MataKuliah;
import com.srss.backend.exception.ServiceException;
import com.srss.backend.service.MataKuliahService;

@ExtendWith(MockitoExtension.class)
class MataKuliahControllerTest {

    @Mock
    private MataKuliahService mataKuliahService;

    @InjectMocks
    private MataKuliahController mataKuliahController;

    // 1. Pengujian menampilkan semua mata kuliah
    @Test
    void testGetAllMataKuliah() {
        MataKuliah mataKuliah = new MataKuliah();
        mataKuliah.setKodeMataKuliah("IF101");
        mataKuliah.setNamaMataKuliah("Pemrograman Java");
        mataKuliah.setSks(3);
        mataKuliah.setSemester(3);
        mataKuliah.setProgramStudi("Teknik Informatika");
        mataKuliah.setDeskripsi("Mempelajari pemrograman Java");

        when(mataKuliahService.getAllMataKuliah())
                .thenReturn(List.of(mataKuliah));

        ResponseEntity<MataKuliahResponse> response =
                mataKuliahController.getAllMataKuliah();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(
                200,
                response.getBody().getStatus().getResponseCode()
        );
        assertEquals(
                1,
                response.getBody().getMataKuliahList().size()
        );

        verify(mataKuliahService).getAllMataKuliah();
    }

    // 2. Pengujian menambahkan mata kuliah
    @Test
    void testAddMataKuliah() {
        MataKuliah mataKuliah = new MataKuliah();
        mataKuliah.setKodeMataKuliah("IF101");
        mataKuliah.setNamaMataKuliah("Pemrograman Java");
        mataKuliah.setSks(3);
        mataKuliah.setSemester(3);
        mataKuliah.setProgramStudi("Teknik Informatika");
        mataKuliah.setDeskripsi("Mempelajari pemrograman Java");

        doNothing().when(mataKuliahService)
                .saveMataKuliah(mataKuliah);

        ResponseEntity<Status> response =
                mataKuliahController.addMataKuliah(mataKuliah);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(200, response.getBody().getResponseCode());
        assertEquals(
                "Success",
                response.getBody().getResponseMessage()
        );

        verify(mataKuliahService).saveMataKuliah(mataKuliah);
    }

    // 3. Pengujian error ketika data mata kuliah tidak valid
    @Test
    void testAddMataKuliahInvalidData() {
        MataKuliah mataKuliah = new MataKuliah();
        mataKuliah.setKodeMataKuliah("IF102");

        doThrow(new ServiceException("Nama mata kuliah tidak boleh kosong"))
                .when(mataKuliahService)
                .saveMataKuliah(mataKuliah);

        ResponseEntity<Status> response =
                mataKuliahController.addMataKuliah(mataKuliah);

        assertEquals(
                HttpStatus.BAD_REQUEST,
                response.getStatusCode()
        );
        assertNotNull(response.getBody());
        assertEquals(400, response.getBody().getResponseCode());
        assertEquals(
                "Nama mata kuliah tidak boleh kosong",
                response.getBody().getResponseMessage()
        );

        verify(mataKuliahService).saveMataKuliah(mataKuliah);
    }
}
