package com.srss.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.srss.backend.entity.Mahasiswa;
import com.srss.backend.exception.ServiceException;
import com.srss.backend.repository.MahasiswaRepository;

@Service
public class MahasiswaService {

    @Autowired
    private MahasiswaRepository mahasiswaRepository;

    // Menampilkan semua data mahasiswa
    public List<Mahasiswa> getAllMahasiswa() {
        return mahasiswaRepository.findAll();
    }

    // Validasi data mahasiswa
    private void validateMahasiswa(Mahasiswa mahasiswa) {
        if (mahasiswa == null) {
            throw new ServiceException("Data mahasiswa tidak boleh kosong");
        }

        if (mahasiswa.getNim() == null || mahasiswa.getNim().isBlank()) {
            throw new ServiceException("NIM tidak boleh kosong");
        }

        if (mahasiswa.getNama() == null || mahasiswa.getNama().isBlank()) {
            throw new ServiceException("Nama tidak boleh kosong");
        }

        if (mahasiswa.getJurusan() == null || mahasiswa.getJurusan().isBlank()) {
            throw new ServiceException("Jurusan tidak boleh kosong");
        }

        if (mahasiswa.getJenisKelamin() == null || mahasiswa.getJenisKelamin().isBlank()) {
            throw new ServiceException("Jenis kelamin tidak boleh kosong");
        }

        if (mahasiswa.getAlamat() == null || mahasiswa.getAlamat().isBlank()) {
            throw new ServiceException("Alamat tidak boleh kosong");
        }
    }

    // Menambahkan data mahasiswa
    public void saveMahasiswa(Mahasiswa mahasiswa) {
        validateMahasiswa(mahasiswa);

        if (mahasiswaRepository.existsById(mahasiswa.getNim())) {
            throw new ServiceException("NIM sudah terdaftar");
        }

        mahasiswaRepository.save(mahasiswa);
    }

    // Menampilkan mahasiswa berdasarkan NIM
    public Mahasiswa getMahasiswaByNim(String nim) {
        if (nim == null || nim.isBlank()) {
            throw new ServiceException("NIM tidak boleh kosong");
        }

        return mahasiswaRepository.findById(nim)
                .orElseThrow(() -> new ServiceException(
                    "Mahasiswa dengan NIM " + nim + " tidak ditemukan"
                ));
    }

    // Mengubah data mahasiswa berdasarkan NIM
    public void updateMahasiswa(String nim, Mahasiswa mahasiswa) {
        if (nim == null || nim.isBlank()) {
            throw new ServiceException("NIM tidak boleh kosong");
        }

        validateMahasiswa(mahasiswa);

        Mahasiswa existingMahasiswa = mahasiswaRepository.findById(nim)
                .orElseThrow(() -> new ServiceException(
                    "Mahasiswa dengan NIM " + nim + " tidak ditemukan"
                ));

        mahasiswa.setNim(existingMahasiswa.getNim());
        mahasiswaRepository.save(mahasiswa);
    }

    // Menghapus mahasiswa berdasarkan NIM
    public void deleteMahasiswaByNim(String nim) {
        if (nim == null || nim.isBlank()) {
            throw new ServiceException("NIM tidak boleh kosong");
        }

        if (!mahasiswaRepository.existsById(nim)) {
            throw new ServiceException(
                "Mahasiswa dengan NIM " + nim + " tidak ditemukan"
            );
        }

        // Data yang masih dipakai transaksi ditolak oleh foreign key
        try {
            mahasiswaRepository.deleteById(nim);
        } catch (DataIntegrityViolationException e) {
            throw new ServiceException(
                "Mahasiswa tidak bisa dihapus karena masih dipakai di data KRS atau nilai"
            );
        }
    }
}
