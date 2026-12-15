package com.srss.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "mata_kuliah")
public class MataKuliah {

    @Id
    @Column(name = "kode_mata_kuliah", nullable = false)
    private String kodeMataKuliah;

    @Column(name = "nama_mata_kuliah", nullable = false)
    private String namaMataKuliah;

    @Column(name = "sks", nullable = false)
    private Integer sks;

    @Column(name = "semester", nullable = false)
    private Integer semester;

    @Column(name = "program_studi", nullable = false)
    private String programStudi;

    @Column(name = "deskripsi", nullable = false)
    private String deskripsi;

    public String getKodeMataKuliah() {
        return kodeMataKuliah;
    }

    public void setKodeMataKuliah(String kodeMataKuliah) {
        this.kodeMataKuliah = kodeMataKuliah;
    }

    public String getNamaMataKuliah() {
        return namaMataKuliah;
    }

    public void setNamaMataKuliah(String namaMataKuliah) {
        this.namaMataKuliah = namaMataKuliah;
    }

    public Integer getSks() {
        return sks;
    }

    public void setSks(Integer sks) {
        this.sks = sks;
    }

    public Integer getSemester() {
        return semester;
    }

    public void setSemester(Integer semester) {
        this.semester = semester;
    }

    public String getProgramStudi() {
        return programStudi;
    }

    public void setProgramStudi(String programStudi) {
        this.programStudi = programStudi;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }
}
