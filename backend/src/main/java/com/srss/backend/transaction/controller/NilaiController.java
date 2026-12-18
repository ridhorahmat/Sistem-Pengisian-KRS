package com.srss.backend.transaction.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.srss.backend.base.model.Status;
import com.srss.backend.exception.ServiceException;
import com.srss.backend.transaction.entity.NilaiEntity;
import com.srss.backend.transaction.model.NilaiResponse;
import com.srss.backend.transaction.service.NilaiService;

@RestController
@RequestMapping("/nilai")
public class NilaiController {

    @Autowired
    private NilaiService nilaiService;

    // Menampilkan semua data nilai
    @GetMapping("/getAll")
    public HttpEntity getAllNilai() {
        Status status = new Status();
        HttpStatus httpStatus = null;
        NilaiResponse allNilai = new NilaiResponse();

        try {
            allNilai.setNilai(nilaiService.getAllNilai());
            httpStatus = HttpStatus.OK;
            status.setResponseMessage("Success");
            status.setResponseCode(HttpStatus.OK.value());
        } catch (ServiceException se) {
            status.setResponseCode(HttpStatus.BAD_REQUEST.value());
            status.setResponseMessage(se.getMessage());
            httpStatus = HttpStatus.BAD_REQUEST;
        } catch (Exception e) {
            status.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
            status.setResponseMessage("Internal Server Error");
            httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
            e.printStackTrace();
        }

        allNilai.setStatus(status);
        return new ResponseEntity<>(allNilai, httpStatus);
    }

    // Menampilkan nilai berdasarkan ID
    @GetMapping("/getById")
    public HttpEntity getNilaiById(@RequestParam Long id) {
        Status status = new Status();
        HttpStatus httpStatus = null;
        NilaiResponse result = new NilaiResponse();

        try {
            result.setNilai(nilaiService.getNilaiById(id));
            httpStatus = HttpStatus.OK;
            status.setResponseMessage("Success");
            status.setResponseCode(HttpStatus.OK.value());
        } catch (ServiceException se) {
            status.setResponseCode(HttpStatus.BAD_REQUEST.value());
            status.setResponseMessage(se.getMessage());
            httpStatus = HttpStatus.BAD_REQUEST;
        } catch (Exception e) {
            status.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
            status.setResponseMessage("Internal Server Error");
            httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
            e.printStackTrace();
        }

        result.setStatus(status);
        return new ResponseEntity<>(result, httpStatus);
    }

    // Menambahkan data nilai
    @PostMapping(value = "/add")
    public HttpEntity addNilai(@RequestBody NilaiEntity nilai) {
        Status status = new Status();
        HttpStatus httpStatus = null;

        try {
            nilaiService.saveNilai(nilai);
            httpStatus = HttpStatus.OK;
            status.setResponseMessage("Success");
            status.setResponseCode(HttpStatus.OK.value());
        } catch (ServiceException se) {
            status.setResponseCode(HttpStatus.BAD_REQUEST.value());
            status.setResponseMessage(se.getMessage());
            httpStatus = HttpStatus.BAD_REQUEST;
        } catch (Exception e) {
            status.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
            status.setResponseMessage("Internal Server Error");
            httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
            e.printStackTrace();
        }

        return new ResponseEntity<>(status, httpStatus);
    }

    // Mengubah data nilai berdasarkan ID
    @PutMapping(value = "/update/{id}")
    public HttpEntity updateNilai(@PathVariable Long id, @RequestBody NilaiEntity nilai) {
        Status status = new Status();
        HttpStatus httpStatus = null;

        try {
            nilaiService.updateNilai(id, nilai);
            httpStatus = HttpStatus.OK;
            status.setResponseMessage("Success");
            status.setResponseCode(HttpStatus.OK.value());
        } catch (ServiceException se) {
            status.setResponseCode(HttpStatus.BAD_REQUEST.value());
            status.setResponseMessage(se.getMessage());
            httpStatus = HttpStatus.BAD_REQUEST;
        } catch (Exception e) {
            status.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
            status.setResponseMessage("Internal Server Error");
            httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
            e.printStackTrace();
        }

        return new ResponseEntity<>(status, httpStatus);
    }

    // Menghapus data nilai berdasarkan ID
    @DeleteMapping(value = "/deleteById/{id}")
    public HttpEntity deleteNilaiById(@PathVariable Long id) {
        Status status = new Status();
        HttpStatus httpStatus = null;

        try {
            nilaiService.deleteNilaiById(id);
            httpStatus = HttpStatus.OK;
            status.setResponseMessage("Success");
            status.setResponseCode(HttpStatus.OK.value());
        } catch (ServiceException se) {
            status.setResponseCode(HttpStatus.BAD_REQUEST.value());
            status.setResponseMessage(se.getMessage());
            httpStatus = HttpStatus.BAD_REQUEST;
        } catch (Exception e) {
            status.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
            status.setResponseMessage("Internal Server Error");
            httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
            e.printStackTrace();
        }

        return new ResponseEntity<>(status, httpStatus);
    }
}
