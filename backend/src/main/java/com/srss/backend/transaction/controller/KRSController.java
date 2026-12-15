package com.srss.backend.transaction.controller;

import java.util.Collections;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.srss.backend.base.model.Status;
import com.srss.backend.transaction.entity.KRSEntity;
import com.srss.backend.transaction.model.KRSResponse;
import com.srss.backend.transaction.service.KRSService;

@RestController
@RequestMapping("/krs")
public class KRSController {

    private final KRSService krsService;

    public KRSController(KRSService krsService) {
        this.krsService = krsService;
    }

    // Membuat response Status
    private Status createStatus(int code, String message) {
        Status status = new Status();
        status.setResponseCode(code);
        status.setResponseMessage(message);
        return status;
    }

    // Menampilkan seluruh data KRS
    @GetMapping("/getAll")
    public ResponseEntity<KRSResponse> getAllKRS() {

        KRSResponse response = new KRSResponse();

        try {
            List<KRSEntity> data = krsService.getAllKRS();

            response.setStatus(
                    createStatus(200, "Berhasil mengambil data KRS")
            );

            response.setKrsList(data);

            return ResponseEntity.ok(response);

        } catch (Exception e) {

            response.setStatus(
                    createStatus(500, "Gagal mengambil data KRS: " + e.getMessage())
            );

            response.setKrsList(Collections.emptyList());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(response);
        }
    }

    // Menampilkan KRS berdasarkan ID
    @GetMapping("/getById/{id}")
    public ResponseEntity<KRSResponse> getKRSById(
            @PathVariable Long id) {

        KRSResponse response = new KRSResponse();

        try {
            KRSEntity data = krsService.getKRSById(id);

            response.setStatus(
                    createStatus(200, "Data KRS berhasil ditemukan")
            );

            response.setKrsList(Collections.singletonList(data));

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {

            response.setStatus(
                    createStatus(404, e.getMessage())
            );

            response.setKrsList(Collections.emptyList());

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(response);
        }
    }

    // Menambahkan data KRS
    @PostMapping("/add")
    public ResponseEntity<Status> addKRS(
            @RequestBody KRSEntity krs) {

        try {
            krsService.saveKRS(krs);

            return ResponseEntity.ok(
                    createStatus(200, "Data KRS berhasil ditambahkan")
            );

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest().body(
                    createStatus(400, e.getMessage())
            );
        }
    }

    // Mengubah data KRS
    @PutMapping("/update/{id}")
    public ResponseEntity<Status> updateKRS(
            @PathVariable Long id,
            @RequestBody KRSEntity krs) {

        try {
            krsService.updateKRS(id, krs);

            return ResponseEntity.ok(
                    createStatus(200, "Data KRS berhasil diperbarui")
            );

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest().body(
                    createStatus(400, e.getMessage())
            );
        }
    }

    // Menghapus data KRS
    @DeleteMapping("/deleteById/{id}")
    public ResponseEntity<Status> deleteKRS(
            @PathVariable Long id) {

        try {
            krsService.deleteKRS(id);

            return ResponseEntity.ok(
                    createStatus(200, "Data KRS berhasil dihapus")
            );

        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    createStatus(404, e.getMessage())
            );
        }
    }
}
