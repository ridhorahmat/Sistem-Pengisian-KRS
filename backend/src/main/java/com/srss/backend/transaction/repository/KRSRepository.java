package com.srss.backend.transaction.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.srss.backend.transaction.entity.KRSEntity;

@Repository
public interface KRSRepository extends JpaRepository<KRSEntity, Long> {

}
