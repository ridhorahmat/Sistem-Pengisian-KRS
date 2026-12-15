package com.srss.backend.base.model;

import java.util.List;

import com.srss.backend.entity.Mahasiswa;

public class MahasiswaResponse {

    private Status status;
    private List<Mahasiswa> mahasiswaList;

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public List<Mahasiswa> getMahasiswaList() {
        return mahasiswaList;
    }

    public void setMahasiswaList(List<Mahasiswa> mahasiswaList) {
        this.mahasiswaList = mahasiswaList;
    }
}
