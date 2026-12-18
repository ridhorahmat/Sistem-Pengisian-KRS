package com.srss.frontendmahasiswa.model;

public class Nilai {
    private Long id;
    private String noTransaksi;
    private Mahasiswa mahasiswa;
    private MataKuliah mataKuliah;
    private Dosen dosen;
    private String tahunAkademik;
    private Double nilaiTugas;
    private Double nilaiUts;
    private Double nilaiUas;
    private Double nilaiAkhir;
    private String grade;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNoTransaksi() {
        return noTransaksi;
    }

    public void setNoTransaksi(String noTransaksi) {
        this.noTransaksi = noTransaksi;
    }

    public Mahasiswa getMahasiswa() {
        return mahasiswa;
    }

    public void setMahasiswa(Mahasiswa mahasiswa) {
        this.mahasiswa = mahasiswa;
    }

    public MataKuliah getMataKuliah() {
        return mataKuliah;
    }

    public void setMataKuliah(MataKuliah mataKuliah) {
        this.mataKuliah = mataKuliah;
    }

    public Dosen getDosen() {
        return dosen;
    }

    public void setDosen(Dosen dosen) {
        this.dosen = dosen;
    }

    public String getTahunAkademik() {
        return tahunAkademik;
    }

    public void setTahunAkademik(String tahunAkademik) {
        this.tahunAkademik = tahunAkademik;
    }

    public Double getNilaiTugas() {
        return nilaiTugas;
    }

    public void setNilaiTugas(Double nilaiTugas) {
        this.nilaiTugas = nilaiTugas;
    }

    public Double getNilaiUts() {
        return nilaiUts;
    }

    public void setNilaiUts(Double nilaiUts) {
        this.nilaiUts = nilaiUts;
    }

    public Double getNilaiUas() {
        return nilaiUas;
    }

    public void setNilaiUas(Double nilaiUas) {
        this.nilaiUas = nilaiUas;
    }

    public Double getNilaiAkhir() {
        return nilaiAkhir;
    }

    public void setNilaiAkhir(Double nilaiAkhir) {
        this.nilaiAkhir = nilaiAkhir;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }
}
