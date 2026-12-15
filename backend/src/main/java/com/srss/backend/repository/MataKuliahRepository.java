package com.srss.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.srss.backend.entity.MataKuliah;

@Repository
public interface MataKuliahRepository
        extends JpaRepository<MataKuliah, String> {

    MataKuliah findByKodeMataKuliah(String kodeMataKuliah);

}
