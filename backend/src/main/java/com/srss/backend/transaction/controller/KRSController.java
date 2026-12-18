package com.srss.backend.transaction.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.srss.backend.base.model.Status;
import com.srss.backend.exception.ServiceException;
import com.srss.backend.transaction.entity.KRSEntity;
import com.srss.backend.transaction.model.KRSResponse;
import com.srss.backend.transaction.service.KRSService;

@RestController
@RequestMapping("/krs")
public class KRSController {

    @Autowired
    private KRSService krsService;

    // Menampilkan semua data KRS
    @GetMapping("/getAll")
    public HttpEntity getAllKRS() {
        Status status = new Status();
        HttpStatus httpStatus = null;
        KRSResponse allKRS = new KRSResponse();

        try {
            allKRS.setKrs(krsService.getAllKRS());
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

        allKRS.setStatus(status);
        return new ResponseEntity<>(allKRS, httpStatus);
    }

    // Menampilkan KRS berdasarkan ID
    @GetMapping("/getById")
    public HttpEntity getKRSById(@RequestParam Long id) {
        Status status = new Status();
        HttpStatus httpStatus = null;
        KRSResponse result = new KRSResponse();

        try {
            result.setKrs(krsService.getKRSById(id));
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

    // Menambahkan data KRS
    @PostMapping(value = "/add")
    public HttpEntity addKRS(@RequestBody KRSEntity krs) {
        Status status = new Status();
        HttpStatus httpStatus = null;

        try {
            krsService.saveKRS(krs);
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

    // Mengubah data KRS berdasarkan ID
    @PutMapping(value = "/update/{id}")
    public HttpEntity updateKRS(@PathVariable Long id, @RequestBody KRSEntity krs) {
        Status status = new Status();
        HttpStatus httpStatus = null;

        try {
            krsService.updateKRS(id, krs);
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

    // Menghapus data KRS berdasarkan ID
    @DeleteMapping(value = "/deleteById/{id}")
    public HttpEntity deleteKRSById(@PathVariable Long id) {
        Status status = new Status();
        HttpStatus httpStatus = null;

        try {
            krsService.deleteKRSById(id);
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
