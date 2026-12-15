package com.srss.backend.controller;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.srss.backend.base.model.DosenResponse;
import com.srss.backend.base.model.Status;
import com.srss.backend.entity.Dosen;
import com.srss.backend.exception.ServiceException;
import com.srss.backend.service.DosenService;

@RestController
@RequestMapping("/dosen")
public class DosenController {

    @Autowired
    private DosenService dosenService;

    // Menampilkan semua data dosen
    @GetMapping("/getAll")
    public ResponseEntity<DosenResponse> getAllDosen() {
        Status status = new Status();
        DosenResponse response = new DosenResponse();

        try {
            response.setDosenList(dosenService.getAllDosen());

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

    // Menambahkan data dosen
    @PostMapping("/add")
    public ResponseEntity<Status> addDosen(@RequestBody Dosen dosen) {
        Status status = new Status();

        try {
            dosenService.saveDosen(dosen);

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

    // Menampilkan dosen berdasarkan NIDN
    @GetMapping("/getById/{nidn}")
    public ResponseEntity<DosenResponse> getDosenByNidn(
            @PathVariable String nidn) {
        Status status = new Status();
        DosenResponse response = new DosenResponse();

        try {
            Dosen dosen = dosenService.getDosenByNidn(nidn);

            response.setDosenList(Collections.singletonList(dosen));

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

    // Mengubah data dosen berdasarkan NIDN
    @PutMapping("/update/{nidn}")
    public ResponseEntity<Status> updateDosen(
            @PathVariable String nidn,
            @RequestBody Dosen dosen) {
        Status status = new Status();

        try {
            dosenService.updateDosen(nidn, dosen);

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

    // Menghapus data dosen berdasarkan NIDN
    @DeleteMapping("/deleteById/{nidn}")
    public ResponseEntity<Status> deleteDosen(
            @PathVariable String nidn) {
        Status status = new Status();

        try {
            dosenService.deleteDosenByNidn(nidn);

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
