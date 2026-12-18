package com.srss.frontendmahasiswa.model;

import java.util.List;

public class KRSResponse {

    private Status status;
    private List<KRS> krs;

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public List<KRS> getKrs() {
        return krs;
    }

    public void setKrs(List<KRS> krs) {
        this.krs = krs;
    }
}
