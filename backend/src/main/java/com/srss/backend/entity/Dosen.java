package com.srss.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "dosen")
public class Dosen {

    @Id
    @Column(name = "nidn", nullable = false)
    private String nidn;

    @Column(name = "nama", nullable = false)
    private String nama;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "no_telepon", nullable = false)
    private String noTelepon;

    @Column(name = "alamat", nullable = false)
    private String alamat;

    @Column(name = "bidang_keahlian", nullable = false)
    private String bidangKeahlian;

    public String getNidn() {
        return nidn;
    }

    public void setNidn(String nidn) {
        this.nidn = nidn;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public void setNoTelepon(String noTelepon) {
        this.noTelepon = noTelepon;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getBidangKeahlian() {
        return bidangKeahlian;
    }

    public void setBidangKeahlian(String bidangKeahlian) {
        this.bidangKeahlian = bidangKeahlian;
    }
}
