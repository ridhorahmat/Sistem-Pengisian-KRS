package com.srss.frontendmahasiswa.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.srss.frontendmahasiswa.exception.ServiceException;
import com.srss.frontendmahasiswa.model.Nilai;
import com.srss.frontendmahasiswa.model.NilaiResponse;
import com.srss.frontendmahasiswa.model.Status;
import com.srss.frontendmahasiswa.process.DosenProcess;
import com.srss.frontendmahasiswa.process.MahasiswaProcess;
import com.srss.frontendmahasiswa.process.MataKuliahProcess;
import com.srss.frontendmahasiswa.process.NilaiProcess;

@Controller
@RequestMapping("/nilai")
public class NilaiController {

    private static final String PESAN_SERVER =
            "Server sedang bermasalah, pastikan backend sudah dijalankan";

    @Autowired
    private NilaiProcess nilaiProcess;

    @Autowired
    private MahasiswaProcess mahasiswaProcess;

    @Autowired
    private MataKuliahProcess mataKuliahProcess;

    @Autowired
    private DosenProcess dosenProcess;

    // Menampilkan semua data nilai
    @GetMapping({"", "/"})
    public String getAllNilai(Model model) {
        NilaiResponse nilaiResponse = new NilaiResponse();

        try {
            nilaiResponse = nilaiProcess.getAllNilai();
            model.addAttribute("nilaiList", nilaiResponse.getNilai());
        } catch (ServiceException se) {
            System.out.println("ServiceException : " + se.getMessage());
            model.addAttribute("nilaiList", null);
            model.addAttribute("toastMessage", se.getMessage());
            model.addAttribute("toastType", "failed");
        } catch (Exception e) {
            System.out.println("Exception : " + e.getMessage());
            model.addAttribute("nilaiList", null);
            model.addAttribute("toastMessage", PESAN_SERVER);
            model.addAttribute("toastType", "failed");
        }

        return "nilai/showAll";
    }

    // Menampilkan detail nilai
    @GetMapping("/detail")
    public String detailNilai(@RequestParam Long id, Model model,
                              RedirectAttributes redirectAttributes) {
        try {
            Nilai nilai = nilaiProcess.getNilaiById(id).getNilai().get(0);
            model.addAttribute("nilai", nilai);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("toastMessage", "Data nilai tidak ditemukan");
            redirectAttributes.addFlashAttribute("toastType", "failed");
            return "redirect:/nilai/";
        }

        return "nilai/detail";
    }

    // Menampilkan form tambah nilai
    @GetMapping("/add")
    public String addNilai(Model model, RedirectAttributes redirectAttributes) {
        try {
            model.addAttribute("nilai", new Nilai());
            model.addAttribute("mahasiswaList", mahasiswaProcess.getAllMahasiswa().getMahasiswaList());
            model.addAttribute("mataKuliahList", mataKuliahProcess.getAllMataKuliah().getMataKuliahList());
            model.addAttribute("dosenList", dosenProcess.getAllDosen().getDosenList());
        } catch (Exception e) {
            System.out.println("Exception : " + e.getMessage());
            redirectAttributes.addFlashAttribute("toastMessage", PESAN_SERVER);
            redirectAttributes.addFlashAttribute("toastType", "failed");
            return "redirect:/nilai/";
        }

        return "nilai/add";
    }

    // Menyimpan data nilai
    @PostMapping("/add")
    public String addNilai(@ModelAttribute Nilai nilai, RedirectAttributes redirectAttributes) {
        Status status = new Status();

        try {
            status = nilaiProcess.saveNilai(nilai);
            redirectAttributes.addFlashAttribute("toastMessage", status.getResponseMessage());
            redirectAttributes.addFlashAttribute("toastType", "success");
        } catch (ServiceException se) {
            System.out.println("ServiceException : " + se.getMessage());
            redirectAttributes.addFlashAttribute("toastMessage", se.getMessage());
            redirectAttributes.addFlashAttribute("toastType", "failed");
        } catch (Exception e) {
            System.out.println("Exception : " + e.getMessage());
            redirectAttributes.addFlashAttribute("toastMessage", PESAN_SERVER);
            redirectAttributes.addFlashAttribute("toastType", "failed");
        }

        return "redirect:/nilai/";
    }

    // Menampilkan form edit nilai
    @GetMapping("/update")
    public String updateNilai(@RequestParam Long id, Model model,
                              RedirectAttributes redirectAttributes) {
        try {
            Nilai nilai = nilaiProcess.getNilaiById(id).getNilai().get(0);
            model.addAttribute("nilai", nilai);
            model.addAttribute("mahasiswaList", mahasiswaProcess.getAllMahasiswa().getMahasiswaList());
            model.addAttribute("mataKuliahList", mataKuliahProcess.getAllMataKuliah().getMataKuliahList());
            model.addAttribute("dosenList", dosenProcess.getAllDosen().getDosenList());
        } catch (ServiceException se) {
            System.out.println("ServiceException : " + se.getMessage());
            redirectAttributes.addFlashAttribute("toastMessage", se.getMessage());
            redirectAttributes.addFlashAttribute("toastType", "failed");
            return "redirect:/nilai/";
        } catch (Exception e) {
            System.out.println("Exception : " + e.getMessage());
            redirectAttributes.addFlashAttribute("toastMessage", PESAN_SERVER);
            redirectAttributes.addFlashAttribute("toastType", "failed");
            return "redirect:/nilai/";
        }

        return "nilai/edit";
    }

    // Mengubah data nilai
    @PostMapping("/update")
    public String updateNilai(@ModelAttribute Nilai nilai, RedirectAttributes redirectAttributes) {
        Status status = new Status();

        try {
            status = nilaiProcess.updateNilai(nilai);
            redirectAttributes.addFlashAttribute("toastMessage", status.getResponseMessage());
            redirectAttributes.addFlashAttribute("toastType", "success");
        } catch (ServiceException se) {
            System.out.println("ServiceException : " + se.getMessage());
            redirectAttributes.addFlashAttribute("toastMessage", se.getMessage());
            redirectAttributes.addFlashAttribute("toastType", "failed");
        } catch (Exception e) {
            System.out.println("Exception : " + e.getMessage());
            redirectAttributes.addFlashAttribute("toastMessage", PESAN_SERVER);
            redirectAttributes.addFlashAttribute("toastType", "failed");
        }

        return "redirect:/nilai/";
    }

    // Menghapus data nilai
    @PostMapping("/delete")
    public String deleteNilaiById(@ModelAttribute Nilai nilai, RedirectAttributes redirectAttributes) {
        Status status = new Status();

        try {
            status = nilaiProcess.deleteNilaiById(nilai.getId());
            redirectAttributes.addFlashAttribute("toastMessage", status.getResponseMessage());
            redirectAttributes.addFlashAttribute("toastType", "success");
        } catch (ServiceException se) {
            System.out.println("ServiceException : " + se.getMessage());
            redirectAttributes.addFlashAttribute("toastMessage", se.getMessage());
            redirectAttributes.addFlashAttribute("toastType", "failed");
        } catch (Exception e) {
            System.out.println("Exception : " + e.getMessage());
            redirectAttributes.addFlashAttribute("toastMessage", PESAN_SERVER);
            redirectAttributes.addFlashAttribute("toastType", "failed");
        }

        return "redirect:/nilai/";
    }
}
