package com.srss.backend.transaction.model;

import java.util.List;

import com.srss.backend.base.model.Status;
import com.srss.backend.transaction.entity.NilaiEntity;

public class NilaiResponse {

    private Status status;

    private List<NilaiEntity> nilai;

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public List<NilaiEntity> getNilai() {
        return nilai;
    }

    public void setNilai(List<NilaiEntity> nilai) {
        this.nilai = nilai;
    }
}
