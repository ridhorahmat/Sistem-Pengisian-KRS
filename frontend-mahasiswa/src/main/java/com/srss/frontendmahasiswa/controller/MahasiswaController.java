package com.srss.frontendmahasiswa.controller;

import com.srss.frontendmahasiswa.model.Mahasiswa;
import com.srss.frontendmahasiswa.process.MahasiswaProcess;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class MahasiswaController {

    private final MahasiswaProcess mahasiswaProcess;

    public MahasiswaController(MahasiswaProcess mahasiswaProcess) {
        this.mahasiswaProcess = mahasiswaProcess;
    }

    // Menampilkan seluruh data mahasiswa
    @GetMapping("/mahasiswa")
    public String getAllMahasiswa(Model model) {

        try {
            model.addAttribute(
                    "mahasiswaList",
                    mahasiswaProcess.getAllMahasiswa()
            );

        } catch (Exception e) {
            model.addAttribute("mahasiswaList", null);
            model.addAttribute(
                    "error",
                    "Gagal mengambil data: " + e.getMessage()
            );
        }

        return "mahasiswa/showAll";
    }

    // Menampilkan form tambah mahasiswa
    @GetMapping("/mahasiswa/add")
    public String formMahasiswa(Model model) {

        model.addAttribute("mahasiswa", new Mahasiswa());

        return "mahasiswa/add";
    }

    // Menyimpan mahasiswa baru
    @PostMapping("/mahasiswa/add")
    public String tambahMahasiswa(
            @ModelAttribute Mahasiswa mahasiswa,
            RedirectAttributes redirectAttributes) {

        try {
            mahasiswaProcess.tambahMahasiswa(mahasiswa);

            redirectAttributes.addFlashAttribute(
                    "pesan",
                    "Data mahasiswa berhasil ditambahkan!"
            );

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute(
                    "pesan",
                    "Gagal menambahkan mahasiswa: " + e.getMessage()
            );
        }

        return "redirect:/mahasiswa";
    }

    // Menampilkan form edit mahasiswa berdasarkan NIM
    @GetMapping("/mahasiswa/edit/{nim}")
    public String formEditMahasiswa(
            @PathVariable String nim,
            Model model,
            RedirectAttributes redirectAttributes) {

        try {
            Mahasiswa mahasiswa =
                    mahasiswaProcess.getMahasiswaByNim(nim);

            model.addAttribute("mahasiswa", mahasiswa);

            return "mahasiswa/edit";

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute(
                    "pesan",
                    "Gagal mengambil data mahasiswa: " + e.getMessage()
            );

            return "redirect:/mahasiswa";
        }
    }

    // Memproses perubahan data mahasiswa
    @PostMapping("/mahasiswa/edit/{nim}")
    public String updateMahasiswa(
            @PathVariable String nim,
            @ModelAttribute Mahasiswa mahasiswa,
            RedirectAttributes redirectAttributes) {

        try {
            mahasiswaProcess.updateMahasiswa(nim, mahasiswa);

            redirectAttributes.addFlashAttribute(
                    "pesan",
                    "Data mahasiswa berhasil diperbarui!"
            );

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute(
                    "pesan",
                    "Gagal memperbarui data: " + e.getMessage()
            );
        }

        return "redirect:/mahasiswa";
    }

    // Memproses penghapusan data mahasiswa
    @PostMapping("/mahasiswa/delete")
    public String hapusMahasiswa(
            @ModelAttribute Mahasiswa mahasiswa,
            RedirectAttributes redirectAttributes) {

        try {
            mahasiswaProcess.hapusMahasiswa(mahasiswa.getNim());

            redirectAttributes.addFlashAttribute(
                    "pesan",
                    "Data mahasiswa berhasil dihapus!"
            );

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute(
                    "pesan",
                    "Gagal menghapus data: " + e.getMessage()
            );
        }

        return "redirect:/mahasiswa";
    }
}
