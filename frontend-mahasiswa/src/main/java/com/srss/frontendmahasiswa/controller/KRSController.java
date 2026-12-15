package com.srss.frontendmahasiswa.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.srss.frontendmahasiswa.model.KRS;
import com.srss.frontendmahasiswa.model.Mahasiswa;
import com.srss.frontendmahasiswa.model.MataKuliah;

import com.srss.frontendmahasiswa.process.KRSProcess;
import com.srss.frontendmahasiswa.process.MahasiswaProcess;
import com.srss.frontendmahasiswa.process.MataKuliahProcess;

@Controller
@RequestMapping("/krs")
public class KRSController {

    private final KRSProcess krsProcess;
    private final MahasiswaProcess mahasiswaProcess;
    private final MataKuliahProcess mataKuliahProcess;

    public KRSController(
            KRSProcess krsProcess,
            MahasiswaProcess mahasiswaProcess,
            MataKuliahProcess mataKuliahProcess) {

        this.krsProcess = krsProcess;
        this.mahasiswaProcess = mahasiswaProcess;
        this.mataKuliahProcess = mataKuliahProcess;
    }

    // Menampilkan seluruh data KRS
    @GetMapping
    public String getAllKRS(Model model) {

        model.addAttribute(
                "krsList",
                krsProcess.getAllKRS()
        );

        return "krs/showAll";
    }

    // Menampilkan form tambah KRS
    @GetMapping("/add")
    public String tambahKRS(Model model) {

        KRS krs = new KRS();
        krs.setMahasiswa(new Mahasiswa());
        krs.setMataKuliah(new MataKuliah());

        model.addAttribute("krs", krs);

        model.addAttribute(
                "mahasiswaList",
                mahasiswaProcess.getAllMahasiswa()
        );

        model.addAttribute(
                "mataKuliahList",
                mataKuliahProcess.getAllMataKuliah()
        );

        return "krs/add";
    }

    // Menyimpan data KRS
    @PostMapping("/add")
    public String simpanKRS(
            @ModelAttribute KRS krs,
            RedirectAttributes redirectAttributes) {

        try {
            krsProcess.tambahKRS(krs);

            redirectAttributes.addFlashAttribute(
                    "pesan",
                    "Data KRS berhasil ditambahkan!"
            );

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute(
                    "pesan",
                    "Gagal menambahkan KRS: " + e.getMessage()
            );
        }

        return "redirect:/krs";
    }

    // Menampilkan form edit KRS
    @GetMapping("/edit/{id}")
    public String editKRS(
            @PathVariable Long id,
            Model model) {

        model.addAttribute(
                "krs",
                krsProcess.getKRSById(id)
        );

        model.addAttribute(
                "mahasiswaList",
                mahasiswaProcess.getAllMahasiswa()
        );

        model.addAttribute(
                "mataKuliahList",
                mataKuliahProcess.getAllMataKuliah()
        );

        return "krs/edit";
    }

    // Memperbarui data KRS
    @PostMapping("/update")
    public String updateKRS(
            @ModelAttribute KRS krs,
            RedirectAttributes redirectAttributes) {

        try {
            krsProcess.updateKRS(krs.getId(), krs);

            redirectAttributes.addFlashAttribute(
                    "pesan",
                    "Data KRS berhasil diperbarui!"
            );

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute(
                    "pesan",
                    "Gagal memperbarui KRS: " + e.getMessage()
            );
        }

        return "redirect:/krs";
    }

    // Menghapus data KRS
    @PostMapping("/delete")
    public String hapusKRS(
            @RequestParam Long id,
            RedirectAttributes redirectAttributes) {

        try {
            krsProcess.hapusKRS(id);

            redirectAttributes.addFlashAttribute(
                    "pesan",
                    "Data KRS berhasil dihapus!"
            );

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute(
                    "pesan",
                    "Gagal menghapus KRS: " + e.getMessage()
            );
        }

        return "redirect:/krs";
    }
}
