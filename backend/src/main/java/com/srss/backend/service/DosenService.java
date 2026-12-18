package com.srss.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.srss.backend.entity.Dosen;
import com.srss.backend.exception.ServiceException;
import com.srss.backend.repository.DosenRepository;

@Service
public class DosenService {

    @Autowired
    private DosenRepository dosenRepository;

    // Menampilkan semua data dosen
    public List<Dosen> getAllDosen() {
        return dosenRepository.findAll();
    }

    // Validasi data dosen
    private void validateDosen(Dosen dosen) {
        if (dosen == null) {
            throw new ServiceException("Data dosen tidak boleh kosong");
        }

        if (dosen.getNidn() == null || dosen.getNidn().isBlank()) {
            throw new ServiceException("NIDN tidak boleh kosong");
        }

        if (dosen.getNama() == null || dosen.getNama().isBlank()) {
            throw new ServiceException("Nama dosen tidak boleh kosong");
        }

        if (dosen.getEmail() == null || dosen.getEmail().isBlank()) {
            throw new ServiceException("Email tidak boleh kosong");
        }

        if (dosen.getNoTelepon() == null || dosen.getNoTelepon().isBlank()) {
            throw new ServiceException("Nomor telepon tidak boleh kosong");
        }

        if (dosen.getAlamat() == null || dosen.getAlamat().isBlank()) {
            throw new ServiceException("Alamat tidak boleh kosong");
        }

        if (dosen.getBidangKeahlian() == null || dosen.getBidangKeahlian().isBlank()) {
            throw new ServiceException("Bidang keahlian tidak boleh kosong");
        }
    }

    // Menambahkan data dosen
    public void saveDosen(Dosen dosen) {
        validateDosen(dosen);

        if (dosenRepository.existsById(dosen.getNidn())) {
            throw new ServiceException("NIDN sudah terdaftar");
        }

        dosenRepository.save(dosen);
    }

    // Menampilkan dosen berdasarkan NIDN
    public Dosen getDosenByNidn(String nidn) {
        if (nidn == null || nidn.isBlank()) {
            throw new ServiceException("NIDN tidak boleh kosong");
        }

        return dosenRepository.findById(nidn)
                .orElseThrow(() -> new ServiceException(
                    "Dosen dengan NIDN " + nidn + " tidak ditemukan"
                ));
    }

    // Mengubah data dosen berdasarkan NIDN
    public void updateDosen(String nidn, Dosen dosen) {
        if (nidn == null || nidn.isBlank()) {
            throw new ServiceException("NIDN tidak boleh kosong");
        }

        Dosen existingDosen = dosenRepository.findById(nidn)
                .orElseThrow(() -> new ServiceException(
                    "Dosen dengan NIDN " + nidn + " tidak ditemukan"
                ));

        dosen.setNidn(existingDosen.getNidn());
        validateDosen(dosen);

        dosenRepository.save(dosen);
    }

    // Menghapus data dosen berdasarkan NIDN
    public void deleteDosenByNidn(String nidn) {
        if (nidn == null || nidn.isBlank()) {
            throw new ServiceException("NIDN tidak boleh kosong");
        }

        if (!dosenRepository.existsById(nidn)) {
            throw new ServiceException(
                "Dosen dengan NIDN " + nidn + " tidak ditemukan"
            );
        }

        // Data yang masih dipakai transaksi ditolak oleh foreign key
        try {
            dosenRepository.deleteById(nidn);
        } catch (DataIntegrityViolationException e) {
            throw new ServiceException(
                "Dosen tidak bisa dihapus karena masih dipakai di data mata kuliah atau nilai"
            );
        }
    }
}
