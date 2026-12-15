package com.srss.backend.controller;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.srss.backend.base.model.MahasiswaResponse;
import com.srss.backend.base.model.Status;
import com.srss.backend.entity.Mahasiswa;
import com.srss.backend.exception.ServiceException;
import com.srss.backend.service.MahasiswaService;

@RestController
@RequestMapping("/mahasiswa")
public class MahasiswaController {

    @Autowired
    private MahasiswaService mahasiswaService;

    // Menampilkan semua data mahasiswa
    @GetMapping("/getAll")
    public ResponseEntity<MahasiswaResponse> getAllMahasiswa() {
        Status status = new Status();
        MahasiswaResponse response = new MahasiswaResponse();

        try {
            response.setMahasiswaList(mahasiswaService.getAllMahasiswa());

            status.setResponseCode(HttpStatus.OK.value());
            status.setResponseMessage("Success");
            response.setStatus(status);

            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (Exception e) {
            status.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
            status.setResponseMessage("Internal Server Error");
            response.setStatus(status);

            return new ResponseEntity<>(
                response, HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    // Menambahkan data mahasiswa
    @PostMapping("/add")
    public ResponseEntity<Status> addMahasiswa(
            @RequestBody Mahasiswa mahasiswa) {
        Status status = new Status();

        try {
            mahasiswaService.saveMahasiswa(mahasiswa);

            status.setResponseCode(HttpStatus.OK.value());
            status.setResponseMessage("Success");

            return new ResponseEntity<>(status, HttpStatus.OK);

        } catch (ServiceException e) {
            status.setResponseCode(HttpStatus.BAD_REQUEST.value());
            status.setResponseMessage(e.getMessage());

            return new ResponseEntity<>(status, HttpStatus.BAD_REQUEST);

        } catch (Exception e) {
            status.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
            status.setResponseMessage("Internal Server Error");

            return new ResponseEntity<>(
                status, HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    // Menampilkan mahasiswa berdasarkan NIM
    @GetMapping("/getById/{nim}")
    public ResponseEntity<MahasiswaResponse> getMahasiswaByNim(
            @PathVariable String nim) {
        Status status = new Status();
        MahasiswaResponse response = new MahasiswaResponse();

        try {
            Mahasiswa mahasiswa = mahasiswaService.getMahasiswaByNim(nim);

            response.setMahasiswaList(
                Collections.singletonList(mahasiswa)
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
            status.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
            status.setResponseMessage("Internal Server Error");
            response.setStatus(status);

            return new ResponseEntity<>(
                response, HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    // Mengubah data mahasiswa berdasarkan NIM
    @PutMapping("/update/{nim}")
    public ResponseEntity<Status> updateMahasiswa(
            @PathVariable String nim,
            @RequestBody Mahasiswa mahasiswa) {
        Status status = new Status();

        try {
            mahasiswaService.updateMahasiswa(nim, mahasiswa);

            status.setResponseCode(HttpStatus.OK.value());
            status.setResponseMessage("Success");

            return new ResponseEntity<>(status, HttpStatus.OK);

        } catch (ServiceException e) {
            status.setResponseCode(HttpStatus.BAD_REQUEST.value());
            status.setResponseMessage(e.getMessage());

            return new ResponseEntity<>(status, HttpStatus.BAD_REQUEST);

        } catch (Exception e) {
            status.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
            status.setResponseMessage("Internal Server Error");

            return new ResponseEntity<>(
                status, HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    // Menghapus mahasiswa berdasarkan NIM
    @DeleteMapping("/deleteById/{nim}")
    public ResponseEntity<Status> deleteMahasiswa(
            @PathVariable String nim) {
        Status status = new Status();

        try {
            mahasiswaService.deleteMahasiswaByNim(nim);

            status.setResponseCode(HttpStatus.OK.value());
            status.setResponseMessage("Success");

            return new ResponseEntity<>(status, HttpStatus.OK);

        } catch (ServiceException e) {
            status.setResponseCode(HttpStatus.BAD_REQUEST.value());
            status.setResponseMessage(e.getMessage());

            return new ResponseEntity<>(status, HttpStatus.BAD_REQUEST);

        } catch (Exception e) {
            status.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
            status.setResponseMessage("Internal Server Error");

            return new ResponseEntity<>(
                status, HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }
}
