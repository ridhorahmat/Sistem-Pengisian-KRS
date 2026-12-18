package com.srss.frontendmahasiswa.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.srss.frontendmahasiswa.exception.ServiceException;
import com.srss.frontendmahasiswa.model.MataKuliah;
import com.srss.frontendmahasiswa.model.MataKuliahResponse;
import com.srss.frontendmahasiswa.model.Status;
import com.srss.frontendmahasiswa.process.DosenProcess;
import com.srss.frontendmahasiswa.process.MataKuliahProcess;

@Controller
@RequestMapping("/mata-kuliah")
public class MataKuliahController {

    private static final String PESAN_SERVER =
            "Server sedang bermasalah, pastikan backend sudah dijalankan";

    @Autowired
    private MataKuliahProcess mataKuliahProcess;

    @Autowired
    private DosenProcess dosenProcess;

    // Menampilkan semua data mata kuliah
    @GetMapping({"", "/"})
    public String getAllMataKuliah(Model model) {
        MataKuliahResponse mataKuliahResponse = new MataKuliahResponse();

        try {
            mataKuliahResponse = mataKuliahProcess.getAllMataKuliah();
            model.addAttribute("mataKuliahList", mataKuliahResponse.getMataKuliahList());
        } catch (ServiceException se) {
            System.out.println("ServiceException : " + se.getMessage());
            model.addAttribute("mataKuliahList", null);
            model.addAttribute("toastMessage", se.getMessage());
            model.addAttribute("toastType", "failed");
        } catch (Exception e) {
            System.out.println("Exception : " + e.getMessage());
            model.addAttribute("mataKuliahList", null);
            model.addAttribute("toastMessage", PESAN_SERVER);
            model.addAttribute("toastType", "failed");
        }

        return "mata-kuliah/showAll";
    }

    // Menampilkan detail mata kuliah
    @GetMapping("/detail")
    public String detailMataKuliah(@RequestParam String id, Model model,
                              RedirectAttributes redirectAttributes) {
        try {
            MataKuliah mataKuliah = mataKuliahProcess.getMataKuliahById(id).getMataKuliahList().get(0);
            model.addAttribute("mataKuliah", mataKuliah);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("toastMessage", "Data mata kuliah tidak ditemukan");
            redirectAttributes.addFlashAttribute("toastType", "failed");
            return "redirect:/mata-kuliah/";
        }

        return "mata-kuliah/detail";
    }

    // Menampilkan form tambah mata kuliah
    @GetMapping("/add")
    public String addMataKuliah(Model model, RedirectAttributes redirectAttributes) {
        try {
            model.addAttribute("mataKuliah", new MataKuliah());
            model.addAttribute("dosenList", dosenProcess.getAllDosen().getDosenList());
        } catch (Exception e) {
            System.out.println("Exception : " + e.getMessage());
            redirectAttributes.addFlashAttribute("toastMessage", PESAN_SERVER);
            redirectAttributes.addFlashAttribute("toastType", "failed");
            return "redirect:/mata-kuliah/";
        }

        return "mata-kuliah/add";
    }

    // Menyimpan data mata kuliah
    @PostMapping("/add")
    public String addMataKuliah(@ModelAttribute MataKuliah mataKuliah, RedirectAttributes redirectAttributes) {
        Status status = new Status();

        try {
            status = mataKuliahProcess.saveMataKuliah(mataKuliah);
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

        return "redirect:/mata-kuliah/";
    }

    // Menampilkan form edit mata kuliah
    @GetMapping("/update")
    public String updateMataKuliah(@RequestParam String id, Model model,
                              RedirectAttributes redirectAttributes) {
        try {
            MataKuliah mataKuliah = mataKuliahProcess.getMataKuliahById(id).getMataKuliahList().get(0);
            model.addAttribute("mataKuliah", mataKuliah);
            model.addAttribute("dosenList", dosenProcess.getAllDosen().getDosenList());
        } catch (ServiceException se) {
            System.out.println("ServiceException : " + se.getMessage());
            redirectAttributes.addFlashAttribute("toastMessage", se.getMessage());
            redirectAttributes.addFlashAttribute("toastType", "failed");
            return "redirect:/mata-kuliah/";
        } catch (Exception e) {
            System.out.println("Exception : " + e.getMessage());
            redirectAttributes.addFlashAttribute("toastMessage", PESAN_SERVER);
            redirectAttributes.addFlashAttribute("toastType", "failed");
            return "redirect:/mata-kuliah/";
        }

        return "mata-kuliah/edit";
    }

    // Mengubah data mata kuliah
    @PostMapping("/update")
    public String updateMataKuliah(@ModelAttribute MataKuliah mataKuliah, RedirectAttributes redirectAttributes) {
        Status status = new Status();

        try {
            status = mataKuliahProcess.updateMataKuliah(mataKuliah);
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

        return "redirect:/mata-kuliah/";
    }

    // Menghapus data mata kuliah
    @PostMapping("/delete")
    public String deleteMataKuliahById(@ModelAttribute MataKuliah mataKuliah, RedirectAttributes redirectAttributes) {
        Status status = new Status();

        try {
            status = mataKuliahProcess.deleteMataKuliahById(mataKuliah.getKodeMataKuliah());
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

        return "redirect:/mata-kuliah/";
    }
}
