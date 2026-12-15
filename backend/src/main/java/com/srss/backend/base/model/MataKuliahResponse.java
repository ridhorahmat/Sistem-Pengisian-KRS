package com.srss.backend.base.model;

import java.util.List;

import com.srss.backend.entity.MataKuliah;

public class MataKuliahResponse {

    private Status status;
    private List<MataKuliah> mataKuliahList;

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public List<MataKuliah> getMataKuliahList() {
        return mataKuliahList;
    }

    public void setMataKuliahList(List<MataKuliah> mataKuliahList) {
        this.mataKuliahList = mataKuliahList;
    }
}
