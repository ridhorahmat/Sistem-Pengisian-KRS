package com.srss.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.srss.backend.entity.MataKuliah;
import com.srss.backend.exception.ServiceException;
import com.srss.backend.repository.MataKuliahRepository;

@Service
public class MataKuliahService {

    @Autowired
    private MataKuliahRepository mataKuliahRepository;

    // Menampilkan semua data mata kuliah
    public List<MataKuliah> getAllMataKuliah() {
        return mataKuliahRepository.findAll();
    }

    // Validasi data mata kuliah
    private void validateMataKuliah(MataKuliah mataKuliah) {
        if (mataKuliah == null) {
            throw new ServiceException(
                "Data mata kuliah tidak boleh kosong"
            );
        }

        if (mataKuliah.getKodeMataKuliah() == null
                || mataKuliah.getKodeMataKuliah().isBlank()) {
            throw new ServiceException(
                "Kode mata kuliah tidak boleh kosong"
            );
        }

        if (mataKuliah.getNamaMataKuliah() == null
                || mataKuliah.getNamaMataKuliah().isBlank()) {
            throw new ServiceException(
                "Nama mata kuliah tidak boleh kosong"
            );
        }

        if (mataKuliah.getSks() == null
                || mataKuliah.getSks() < 1
                || mataKuliah.getSks() > 6) {
            throw new ServiceException(
                "SKS harus antara 1 sampai 6"
            );
        }

        if (mataKuliah.getSemester() == null
                || mataKuliah.getSemester() < 1
                || mataKuliah.getSemester() > 14) {
            throw new ServiceException(
                "Semester harus antara 1 sampai 14"
            );
        }

        if (mataKuliah.getProgramStudi() == null
                || mataKuliah.getProgramStudi().isBlank()) {
            throw new ServiceException(
                "Program studi tidak boleh kosong"
            );
        }

        if (mataKuliah.getDeskripsi() == null
                || mataKuliah.getDeskripsi().isBlank()) {
            throw new ServiceException(
                "Deskripsi tidak boleh kosong"
            );
        }
    }

    // Menambahkan data mata kuliah
    public void saveMataKuliah(MataKuliah mataKuliah) {
        validateMataKuliah(mataKuliah);

        if (mataKuliahRepository.existsById(
                mataKuliah.getKodeMataKuliah())) {
            throw new ServiceException(
                "Kode mata kuliah sudah terdaftar"
            );
        }

        mataKuliahRepository.save(mataKuliah);
    }

    // Menampilkan mata kuliah berdasarkan kode
    public MataKuliah getMataKuliahByKode(String kodeMataKuliah) {
        if (kodeMataKuliah == null || kodeMataKuliah.isBlank()) {
            throw new ServiceException(
                "Kode mata kuliah tidak boleh kosong"
            );
        }

        return mataKuliahRepository.findById(kodeMataKuliah)
                .orElseThrow(() -> new ServiceException(
                    "Mata kuliah dengan kode "
                    + kodeMataKuliah + " tidak ditemukan"
                ));
    }

    // Mengubah data mata kuliah
    public void updateMataKuliah(
            String kodeMataKuliah,
            MataKuliah mataKuliah) {

        if (kodeMataKuliah == null || kodeMataKuliah.isBlank()) {
            throw new ServiceException(
                "Kode mata kuliah tidak boleh kosong"
            );
        }

        MataKuliah existingMataKuliah =
                mataKuliahRepository.findById(kodeMataKuliah)
                .orElseThrow(() -> new ServiceException(
                    "Mata kuliah dengan kode "
                    + kodeMataKuliah + " tidak ditemukan"
                ));

        mataKuliah.setKodeMataKuliah(
            existingMataKuliah.getKodeMataKuliah()
        );

        validateMataKuliah(mataKuliah);
        mataKuliahRepository.save(mataKuliah);
    }

    // Menghapus data mata kuliah
    public void deleteMataKuliahByKode(String kodeMataKuliah) {
        if (kodeMataKuliah == null || kodeMataKuliah.isBlank()) {
            throw new ServiceException(
                "Kode mata kuliah tidak boleh kosong"
            );
        }

        if (!mataKuliahRepository.existsById(kodeMataKuliah)) {
            throw new ServiceException(
                "Mata kuliah dengan kode "
                + kodeMataKuliah + " tidak ditemukan"
            );
        }

        mataKuliahRepository.deleteById(kodeMataKuliah);
    }
}
