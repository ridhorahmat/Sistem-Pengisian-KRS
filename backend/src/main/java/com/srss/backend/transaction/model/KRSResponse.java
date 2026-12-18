package com.srss.backend.transaction.model;

import java.util.List;

import com.srss.backend.base.model.Status;
import com.srss.backend.transaction.entity.KRSEntity;

public class KRSResponse {

    private Status status;

    private List<KRSEntity> krs;

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public List<KRSEntity> getKrs() {
        return krs;
    }

    public void setKrs(List<KRSEntity> krs) {
        this.krs = krs;
    }
}
