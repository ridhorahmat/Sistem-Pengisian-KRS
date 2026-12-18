package com.srss.backend.transaction.entity;

import com.srss.backend.entity.Dosen;
import com.srss.backend.entity.Mahasiswa;
import com.srss.backend.entity.MataKuliah;

import jakarta.persistence.*;

@Entity
@Table(name = "nilai")
public class NilaiEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    // Nomor transaksi, diisi otomatis oleh service (contoh: 18122026387)
    @Column(name = "no_transaksi", unique = true)
    private String noTransaksi;

    // Relasi ke tabel Mahasiswa
    @ManyToOne
    @JoinColumn(
        name = "nim",
        referencedColumnName = "nim",
        nullable = false
    )
    private Mahasiswa mahasiswa;

    // Relasi ke tabel Mata Kuliah
    @ManyToOne
    @JoinColumn(
        name = "kode_matkul",
        referencedColumnName = "kode_mata_kuliah",
        nullable = false
    )
    private MataKuliah mataKuliah;

    // Relasi ke tabel Dosen (dosen yang memberi nilai)
    @ManyToOne
    @JoinColumn(
        name = "nidn",
        referencedColumnName = "nidn",
        nullable = false
    )
    private Dosen dosen;

    @Column(name = "tahun_akademik", nullable = false)
    private String tahunAkademik;

    @Column(name = "nilai_tugas", nullable = false)
    private Double nilaiTugas;

    @Column(name = "nilai_uts", nullable = false)
    private Double nilaiUts;

    @Column(name = "nilai_uas", nullable = false)
    private Double nilaiUas;

    // Nilai akhir dan grade dihitung oleh service, bukan diinput
    @Column(name = "nilai_akhir", nullable = false)
    private Double nilaiAkhir;

    @Column(name = "grade", nullable = false)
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
