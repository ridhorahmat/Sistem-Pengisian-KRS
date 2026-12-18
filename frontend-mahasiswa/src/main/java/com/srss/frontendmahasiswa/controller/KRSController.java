package com.srss.frontendmahasiswa.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.srss.frontendmahasiswa.exception.ServiceException;
import com.srss.frontendmahasiswa.model.KRS;
import com.srss.frontendmahasiswa.model.KRSResponse;
import com.srss.frontendmahasiswa.model.Status;
import com.srss.frontendmahasiswa.process.KRSProcess;
import com.srss.frontendmahasiswa.process.MahasiswaProcess;
import com.srss.frontendmahasiswa.process.MataKuliahProcess;

@Controller
@RequestMapping("/krs")
public class KRSController {

    private static final String PESAN_SERVER =
            "Server sedang bermasalah, pastikan backend sudah dijalankan";

    @Autowired
    private KRSProcess krsProcess;

    @Autowired
    private MahasiswaProcess mahasiswaProcess;

    @Autowired
    private MataKuliahProcess mataKuliahProcess;

    // Menampilkan semua data KRS
    @GetMapping({"", "/"})
    public String getAllKRS(Model model) {
        KRSResponse krsResponse = new KRSResponse();

        try {
            krsResponse = krsProcess.getAllKRS();
            model.addAttribute("krsList", krsResponse.getKrs());
        } catch (ServiceException se) {
            System.out.println("ServiceException : " + se.getMessage());
            model.addAttribute("krsList", null);
            model.addAttribute("toastMessage", se.getMessage());
            model.addAttribute("toastType", "failed");
        } catch (Exception e) {
            System.out.println("Exception : " + e.getMessage());
            model.addAttribute("krsList", null);
            model.addAttribute("toastMessage", PESAN_SERVER);
            model.addAttribute("toastType", "failed");
        }

        return "krs/showAll";
    }

    // Menampilkan detail KRS
    @GetMapping("/detail")
    public String detailKRS(@RequestParam Long id, Model model,
                              RedirectAttributes redirectAttributes) {
        try {
            KRS krs = krsProcess.getKRSById(id).getKrs().get(0);
            model.addAttribute("krs", krs);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("toastMessage", "Data KRS tidak ditemukan");
            redirectAttributes.addFlashAttribute("toastType", "failed");
            return "redirect:/krs/";
        }

        return "krs/detail";
    }

    // Menampilkan form tambah KRS
    @GetMapping("/add")
    public String addKRS(Model model, RedirectAttributes redirectAttributes) {
        try {
            model.addAttribute("krs", new KRS());
            model.addAttribute("mahasiswaList", mahasiswaProcess.getAllMahasiswa().getMahasiswaList());
            model.addAttribute("mataKuliahList", mataKuliahProcess.getAllMataKuliah().getMataKuliahList());
        } catch (Exception e) {
            System.out.println("Exception : " + e.getMessage());
            redirectAttributes.addFlashAttribute("toastMessage", PESAN_SERVER);
            redirectAttributes.addFlashAttribute("toastType", "failed");
            return "redirect:/krs/";
        }

        return "krs/add";
    }

    // Menyimpan data KRS
    @PostMapping("/add")
    public String addKRS(@ModelAttribute KRS krs, RedirectAttributes redirectAttributes) {
        Status status = new Status();

        try {
            status = krsProcess.saveKRS(krs);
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

        return "redirect:/krs/";
    }

    // Menampilkan form edit KRS
    @GetMapping("/update")
    public String updateKRS(@RequestParam Long id, Model model,
                              RedirectAttributes redirectAttributes) {
        try {
            KRS krs = krsProcess.getKRSById(id).getKrs().get(0);
            model.addAttribute("krs", krs);
            model.addAttribute("mahasiswaList", mahasiswaProcess.getAllMahasiswa().getMahasiswaList());
            model.addAttribute("mataKuliahList", mataKuliahProcess.getAllMataKuliah().getMataKuliahList());
        } catch (ServiceException se) {
            System.out.println("ServiceException : " + se.getMessage());
            redirectAttributes.addFlashAttribute("toastMessage", se.getMessage());
            redirectAttributes.addFlashAttribute("toastType", "failed");
            return "redirect:/krs/";
        } catch (Exception e) {
            System.out.println("Exception : " + e.getMessage());
            redirectAttributes.addFlashAttribute("toastMessage", PESAN_SERVER);
            redirectAttributes.addFlashAttribute("toastType", "failed");
            return "redirect:/krs/";
        }

        return "krs/edit";
    }

    // Mengubah data KRS
    @PostMapping("/update")
    public String updateKRS(@ModelAttribute KRS krs, RedirectAttributes redirectAttributes) {
        Status status = new Status();

        try {
            status = krsProcess.updateKRS(krs);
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

        return "redirect:/krs/";
    }

    // Menghapus data KRS
    @PostMapping("/delete")
    public String deleteKRSById(@ModelAttribute KRS krs, RedirectAttributes redirectAttributes) {
        Status status = new Status();

        try {
            status = krsProcess.deleteKRSById(krs.getId());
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

        return "redirect:/krs/";
    }
}
