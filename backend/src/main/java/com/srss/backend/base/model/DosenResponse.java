package com.srss.backend.base.model;

import java.util.List;

import com.srss.backend.entity.Dosen;

public class DosenResponse {

    private Status status;
    private List<Dosen> dosenList;

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public List<Dosen> getDosenList() {
        return dosenList;
    }

    public void setDosenList(List<Dosen> dosenList) {
        this.dosenList = dosenList;
    }
}
