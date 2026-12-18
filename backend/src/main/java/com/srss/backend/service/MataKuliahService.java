package com.srss.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.srss.backend.entity.Dosen;
import com.srss.backend.entity.MataKuliah;
import com.srss.backend.exception.ServiceException;
import com.srss.backend.repository.DosenRepository;
import com.srss.backend.repository.MataKuliahRepository;

@Service
public class MataKuliahService {

    @Autowired
    private MataKuliahRepository mataKuliahRepository;

    @Autowired
    private DosenRepository dosenRepository;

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

        if (mataKuliah.getDosen() == null
                || mataKuliah.getDosen().getNidn() == null
                || mataKuliah.getDosen().getNidn().isBlank()) {
            throw new ServiceException(
                "Dosen pengampu tidak boleh kosong"
            );
        }
    }

    // Validasi relasi: dosen pengampu harus ada di data master
    private Dosen cariDosen(MataKuliah mataKuliah) {
        return dosenRepository.findById(mataKuliah.getDosen().getNidn())
                .orElseThrow(() -> new ServiceException(
                    "Dosen tidak ditemukan"
                ));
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

        mataKuliah.setDosen(cariDosen(mataKuliah));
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
        mataKuliah.setDosen(cariDosen(mataKuliah));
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

        // Data yang masih dipakai transaksi ditolak oleh foreign key
        try {
            mataKuliahRepository.deleteById(kodeMataKuliah);
        } catch (DataIntegrityViolationException e) {
            throw new ServiceException(
                "Mata kuliah tidak bisa dihapus karena masih dipakai di data KRS atau nilai"
            );
        }
    }
}
