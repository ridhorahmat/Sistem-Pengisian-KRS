package com.srss.backend.transaction.entity;

import com.srss.backend.entity.Mahasiswa;
import com.srss.backend.entity.MataKuliah;

import jakarta.persistence.*;

@Entity
@Table(name = "krs")
public class KRSEntity {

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

    @Column(name = "semester", nullable = false)
    private Integer semester;

    @Column(name = "tahun_akademik", nullable = false)
    private String tahunAkademik;

    // Getter dan Setter ID
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // Getter dan Setter Nomor Transaksi
    public String getNoTransaksi() {
        return noTransaksi;
    }

    public void setNoTransaksi(String noTransaksi) {
        this.noTransaksi = noTransaksi;
    }

    // Getter dan Setter Mahasiswa
    public Mahasiswa getMahasiswa() {
        return mahasiswa;
    }

    public void setMahasiswa(Mahasiswa mahasiswa) {
        this.mahasiswa = mahasiswa;
    }

    // Getter dan Setter Mata Kuliah
    public MataKuliah getMataKuliah() {
        return mataKuliah;
    }

    public void setMataKuliah(MataKuliah mataKuliah) {
        this.mataKuliah = mataKuliah;
    }

    // Getter dan Setter Semester
    public Integer getSemester() {
        return semester;
    }

    public void setSemester(Integer semester) {
        this.semester = semester;
    }

    // Getter dan Setter Tahun Akademik
    public String getTahunAkademik() {
        return tahunAkademik;
    }

    public void setTahunAkademik(String tahunAkademik) {
        this.tahunAkademik = tahunAkademik;
    }
}
