package com.srss.backend.transaction.model;

import java.util.List;

import com.srss.backend.base.model.Status;
import com.srss.backend.transaction.entity.KRSEntity;

public class KRSResponse {

    private Status status;

    private List<KRSEntity> krsList;

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public List<KRSEntity> getKrsList() {
        return krsList;
    }

    public void setKrsList(List<KRSEntity> krsList) {
        this.krsList = krsList;
    }
}
