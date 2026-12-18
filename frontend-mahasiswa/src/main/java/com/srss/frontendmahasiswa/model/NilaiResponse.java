package com.srss.frontendmahasiswa.model;

import java.util.List;

public class NilaiResponse {

    private Status status;
    private List<Nilai> nilai;

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public List<Nilai> getNilai() {
        return nilai;
    }

    public void setNilai(List<Nilai> nilai) {
        this.nilai = nilai;
    }
}
