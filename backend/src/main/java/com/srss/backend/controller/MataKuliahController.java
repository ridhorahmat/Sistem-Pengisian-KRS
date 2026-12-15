package com.srss.backend.controller;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.srss.backend.base.model.MataKuliahResponse;
import com.srss.backend.base.model.Status;
import com.srss.backend.entity.MataKuliah;
import com.srss.backend.exception.ServiceException;
import com.srss.backend.service.MataKuliahService;

@RestController
@RequestMapping("/mata-kuliah")
public class MataKuliahController {

    @Autowired
    private MataKuliahService mataKuliahService;

    // Menampilkan semua mata kuliah
    @GetMapping("/getAll")
    public ResponseEntity<MataKuliahResponse> getAllMataKuliah() {
        Status status = new Status();
        MataKuliahResponse response = new MataKuliahResponse();

        try {
            response.setMataKuliahList(
                mataKuliahService.getAllMataKuliah()
            );

            status.setResponseCode(HttpStatus.OK.value());
            status.setResponseMessage("Success");
            response.setStatus(status);

            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (Exception e) {
            status.setResponseCode(
                HttpStatus.INTERNAL_SERVER_ERROR.value()
            );
            status.setResponseMessage("Internal Server Error");
            response.setStatus(status);

            return new ResponseEntity<>(
                response, HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    // Menambahkan mata kuliah
    @PostMapping("/add")
    public ResponseEntity<Status> addMataKuliah(
            @RequestBody MataKuliah mataKuliah) {
        Status status = new Status();

        try {
            mataKuliahService.saveMataKuliah(mataKuliah);

            status.setResponseCode(HttpStatus.OK.value());
            status.setResponseMessage("Success");

            return new ResponseEntity<>(status, HttpStatus.OK);

        } catch (ServiceException e) {
            status.setResponseCode(HttpStatus.BAD_REQUEST.value());
            status.setResponseMessage(e.getMessage());

            return new ResponseEntity<>(status, HttpStatus.BAD_REQUEST);

        } catch (Exception e) {
            status.setResponseCode(
                HttpStatus.INTERNAL_SERVER_ERROR.value()
            );
            status.setResponseMessage("Internal Server Error");

            return new ResponseEntity<>(
                status, HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    // Mencari mata kuliah berdasarkan kode
    @GetMapping("/getById/{kodeMataKuliah}")
    public ResponseEntity<MataKuliahResponse> getMataKuliahByKode(
            @PathVariable String kodeMataKuliah) {
        Status status = new Status();
        MataKuliahResponse response = new MataKuliahResponse();

        try {
            MataKuliah mataKuliah =
                mataKuliahService.getMataKuliahByKode(kodeMataKuliah);

            response.setMataKuliahList(
                Collections.singletonList(mataKuliah)
            );

            status.setResponseCode(HttpStatus.OK.value());
            status.setResponseMessage("Success");
            response.setStatus(status);

            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (ServiceException e) {
            status.setResponseCode(HttpStatus.BAD_REQUEST.value());
            status.setResponseMessage(e.getMessage());
            response.setStatus(status);

            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);

        } catch (Exception e) {
            status.setResponseCode(
                HttpStatus.INTERNAL_SERVER_ERROR.value()
            );
            status.setResponseMessage("Internal Server Error");
            response.setStatus(status);

            return new ResponseEntity<>(
                response, HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    // Mengubah mata kuliah
    @PutMapping("/update/{kodeMataKuliah}")
    public ResponseEntity<Status> updateMataKuliah(
            @PathVariable String kodeMataKuliah,
            @RequestBody MataKuliah mataKuliah) {
        Status status = new Status();

        try {
            mataKuliahService.updateMataKuliah(
                kodeMataKuliah, mataKuliah
            );

            status.setResponseCode(HttpStatus.OK.value());
            status.setResponseMessage("Success");

            return new ResponseEntity<>(status, HttpStatus.OK);

        } catch (ServiceException e) {
            status.setResponseCode(HttpStatus.BAD_REQUEST.value());
            status.setResponseMessage(e.getMessage());

            return new ResponseEntity<>(status, HttpStatus.BAD_REQUEST);

        } catch (Exception e) {
            status.setResponseCode(
                HttpStatus.INTERNAL_SERVER_ERROR.value()
            );
            status.setResponseMessage("Internal Server Error");

            return new ResponseEntity<>(
                status, HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    // Menghapus mata kuliah
    @DeleteMapping("/deleteById/{kodeMataKuliah}")
    public ResponseEntity<Status> deleteMataKuliah(
            @PathVariable String kodeMataKuliah) {
        Status status = new Status();

        try {
            mataKuliahService.deleteMataKuliahByKode(kodeMataKuliah);

            status.setResponseCode(HttpStatus.OK.value());
            status.setResponseMessage("Success");

            return new ResponseEntity<>(status, HttpStatus.OK);

        } catch (ServiceException e) {
            status.setResponseCode(HttpStatus.BAD_REQUEST.value());
            status.setResponseMessage(e.getMessage());

            return new ResponseEntity<>(status, HttpStatus.BAD_REQUEST);

        } catch (Exception e) {
            status.setResponseCode(
                HttpStatus.INTERNAL_SERVER_ERROR.value()
            );
            status.setResponseMessage("Internal Server Error");

            return new ResponseEntity<>(
                status, HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }
}
