package com.srss.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.srss.backend.entity.Dosen;

@Repository
public interface DosenRepository extends JpaRepository<Dosen, String> {

    Dosen findByNidn(String nidn);

}
