package com.srss.frontendmahasiswa.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.srss.frontendmahasiswa.exception.ServiceException;
import com.srss.frontendmahasiswa.model.Mahasiswa;
import com.srss.frontendmahasiswa.model.MahasiswaResponse;
import com.srss.frontendmahasiswa.model.Status;
import com.srss.frontendmahasiswa.process.MahasiswaProcess;

@Controller
@RequestMapping("/mahasiswa")
public class MahasiswaController {

    private static final String PESAN_SERVER =
            "Server sedang bermasalah, pastikan backend sudah dijalankan";

    @Autowired
    private MahasiswaProcess mahasiswaProcess;

    // Menampilkan semua data mahasiswa
    @GetMapping({"", "/"})
    public String getAllMahasiswa(Model model) {
        MahasiswaResponse mahasiswaResponse = new MahasiswaResponse();

        try {
            mahasiswaResponse = mahasiswaProcess.getAllMahasiswa();
            model.addAttribute("mahasiswaList", mahasiswaResponse.getMahasiswaList());
        } catch (ServiceException se) {
            System.out.println("ServiceException : " + se.getMessage());
            model.addAttribute("mahasiswaList", null);
            model.addAttribute("toastMessage", se.getMessage());
            model.addAttribute("toastType", "failed");
        } catch (Exception e) {
            System.out.println("Exception : " + e.getMessage());
            model.addAttribute("mahasiswaList", null);
            model.addAttribute("toastMessage", PESAN_SERVER);
            model.addAttribute("toastType", "failed");
        }

        return "mahasiswa/showAll";
    }

    // Menampilkan detail mahasiswa
    @GetMapping("/detail")
    public String detailMahasiswa(@RequestParam String id, Model model,
                              RedirectAttributes redirectAttributes) {
        try {
            Mahasiswa mahasiswa = mahasiswaProcess.getMahasiswaById(id).getMahasiswaList().get(0);
            model.addAttribute("mahasiswa", mahasiswa);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("toastMessage", "Data mahasiswa tidak ditemukan");
            redirectAttributes.addFlashAttribute("toastType", "failed");
            return "redirect:/mahasiswa/";
        }

        return "mahasiswa/detail";
    }

    // Menampilkan form tambah mahasiswa
    @GetMapping("/add")
    public String addMahasiswa(Model model) {
        model.addAttribute("mahasiswa", new Mahasiswa());

        return "mahasiswa/add";
    }

    // Menyimpan data mahasiswa
    @PostMapping("/add")
    public String addMahasiswa(@ModelAttribute Mahasiswa mahasiswa, RedirectAttributes redirectAttributes) {
        Status status = new Status();

        try {
            status = mahasiswaProcess.saveMahasiswa(mahasiswa);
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

        return "redirect:/mahasiswa/";
    }

    // Menampilkan form edit mahasiswa
    @GetMapping("/update")
    public String updateMahasiswa(@RequestParam String id, Model model,
                              RedirectAttributes redirectAttributes) {
        try {
            Mahasiswa mahasiswa = mahasiswaProcess.getMahasiswaById(id).getMahasiswaList().get(0);
            model.addAttribute("mahasiswa", mahasiswa);
        } catch (ServiceException se) {
            System.out.println("ServiceException : " + se.getMessage());
            redirectAttributes.addFlashAttribute("toastMessage", se.getMessage());
            redirectAttributes.addFlashAttribute("toastType", "failed");
            return "redirect:/mahasiswa/";
        } catch (Exception e) {
            System.out.println("Exception : " + e.getMessage());
            redirectAttributes.addFlashAttribute("toastMessage", PESAN_SERVER);
            redirectAttributes.addFlashAttribute("toastType", "failed");
            return "redirect:/mahasiswa/";
        }

        return "mahasiswa/edit";
    }

    // Mengubah data mahasiswa
    @PostMapping("/update")
    public String updateMahasiswa(@ModelAttribute Mahasiswa mahasiswa, RedirectAttributes redirectAttributes) {
        Status status = new Status();

        try {
            status = mahasiswaProcess.updateMahasiswa(mahasiswa);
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

        return "redirect:/mahasiswa/";
    }

    // Menghapus data mahasiswa
    @PostMapping("/delete")
    public String deleteMahasiswaById(@ModelAttribute Mahasiswa mahasiswa, RedirectAttributes redirectAttributes) {
        Status status = new Status();

        try {
            status = mahasiswaProcess.deleteMahasiswaById(mahasiswa.getNim());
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

        return "redirect:/mahasiswa/";
    }
}
