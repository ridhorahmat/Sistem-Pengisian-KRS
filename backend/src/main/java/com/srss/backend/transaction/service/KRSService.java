package com.srss.backend.transaction.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.srss.backend.entity.Mahasiswa;
import com.srss.backend.entity.MataKuliah;
import com.srss.backend.repository.MahasiswaRepository;
import com.srss.backend.repository.MataKuliahRepository;
import com.srss.backend.transaction.entity.KRSEntity;
import com.srss.backend.transaction.repository.KRSRepository;

@Service
public class KRSService {

    private final KRSRepository krsRepository;
    private final MahasiswaRepository mahasiswaRepository;
    private final MataKuliahRepository mataKuliahRepository;

    public KRSService(
            KRSRepository krsRepository,
            MahasiswaRepository mahasiswaRepository,
            MataKuliahRepository mataKuliahRepository) {

        this.krsRepository = krsRepository;
        this.mahasiswaRepository = mahasiswaRepository;
        this.mataKuliahRepository = mataKuliahRepository;
    }

    // Menampilkan seluruh data KRS
    public List<KRSEntity> getAllKRS() {
        return krsRepository.findAll();
    }

    // Menampilkan KRS berdasarkan ID
    public KRSEntity getKRSById(Long id) {

        return krsRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("KRS dengan ID " + id + " tidak ditemukan"));
    }

    // Menambahkan data KRS
    public void saveKRS(KRSEntity krs) {

        Mahasiswa mahasiswa = mahasiswaRepository.findById(
                krs.getMahasiswa().getNim()
        ).orElseThrow(() ->
                new RuntimeException("Mahasiswa tidak ditemukan"));

        MataKuliah mataKuliah = mataKuliahRepository.findById(
                krs.getMataKuliah().getKodeMataKuliah()
        ).orElseThrow(() ->
                new RuntimeException("Mata kuliah tidak ditemukan"));

        krs.setMahasiswa(mahasiswa);
        krs.setMataKuliah(mataKuliah);

        krsRepository.save(krs);
    }

    // Mengubah data KRS
    public void updateKRS(Long id, KRSEntity krs) {

        KRSEntity existingKRS = getKRSById(id);

        Mahasiswa mahasiswa = mahasiswaRepository.findById(
                krs.getMahasiswa().getNim()
        ).orElseThrow(() ->
                new RuntimeException("Mahasiswa tidak ditemukan"));

        MataKuliah mataKuliah = mataKuliahRepository.findById(
                krs.getMataKuliah().getKodeMataKuliah()
        ).orElseThrow(() ->
                new RuntimeException("Mata kuliah tidak ditemukan"));

        existingKRS.setMahasiswa(mahasiswa);
        existingKRS.setMataKuliah(mataKuliah);
        existingKRS.setSemester(krs.getSemester());
        existingKRS.setTahunAkademik(krs.getTahunAkademik());

        krsRepository.save(existingKRS);
    }

    // Menghapus data KRS berdasarkan ID
    public void deleteKRS(Long id) {

        KRSEntity existingKRS = getKRSById(id);

        krsRepository.delete(existingKRS);
    }
}
