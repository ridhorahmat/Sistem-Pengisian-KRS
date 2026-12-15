package com.srss.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.srss.backend.entity.Mahasiswa;

@Repository
public interface MahasiswaRepository
        extends JpaRepository<Mahasiswa, String> {

    Mahasiswa findByNim(String nim);

}
