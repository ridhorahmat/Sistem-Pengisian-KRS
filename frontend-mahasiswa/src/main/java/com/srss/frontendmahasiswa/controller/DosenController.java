package com.srss.frontendmahasiswa.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.srss.frontendmahasiswa.exception.ServiceException;
import com.srss.frontendmahasiswa.model.Dosen;
import com.srss.frontendmahasiswa.model.DosenResponse;
import com.srss.frontendmahasiswa.model.Status;
import com.srss.frontendmahasiswa.process.DosenProcess;

@Controller
@RequestMapping("/dosen")
public class DosenController {

    private static final String PESAN_SERVER =
            "Server sedang bermasalah, pastikan backend sudah dijalankan";

    @Autowired
    private DosenProcess dosenProcess;

    // Menampilkan semua data dosen
    @GetMapping({"", "/"})
    public String getAllDosen(Model model) {
        DosenResponse dosenResponse = new DosenResponse();

        try {
            dosenResponse = dosenProcess.getAllDosen();
            model.addAttribute("dosenList", dosenResponse.getDosenList());
        } catch (ServiceException se) {
            System.out.println("ServiceException : " + se.getMessage());
            model.addAttribute("dosenList", null);
            model.addAttribute("toastMessage", se.getMessage());
            model.addAttribute("toastType", "failed");
        } catch (Exception e) {
            System.out.println("Exception : " + e.getMessage());
            model.addAttribute("dosenList", null);
            model.addAttribute("toastMessage", PESAN_SERVER);
            model.addAttribute("toastType", "failed");
        }

        return "dosen/showAll";
    }

    // Menampilkan detail dosen
    @GetMapping("/detail")
    public String detailDosen(@RequestParam String id, Model model,
                              RedirectAttributes redirectAttributes) {
        try {
            Dosen dosen = dosenProcess.getDosenById(id).getDosenList().get(0);
            model.addAttribute("dosen", dosen);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("toastMessage", "Data dosen tidak ditemukan");
            redirectAttributes.addFlashAttribute("toastType", "failed");
            return "redirect:/dosen/";
        }

        return "dosen/detail";
    }

    // Menampilkan form tambah dosen
    @GetMapping("/add")
    public String addDosen(Model model) {
        model.addAttribute("dosen", new Dosen());

        return "dosen/add";
    }

    // Menyimpan data dosen
    @PostMapping("/add")
    public String addDosen(@ModelAttribute Dosen dosen, RedirectAttributes redirectAttributes) {
        Status status = new Status();

        try {
            status = dosenProcess.saveDosen(dosen);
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

        return "redirect:/dosen/";
    }

    // Menampilkan form edit dosen
    @GetMapping("/update")
    public String updateDosen(@RequestParam String id, Model model,
                              RedirectAttributes redirectAttributes) {
        try {
            Dosen dosen = dosenProcess.getDosenById(id).getDosenList().get(0);
            model.addAttribute("dosen", dosen);
        } catch (ServiceException se) {
            System.out.println("ServiceException : " + se.getMessage());
            redirectAttributes.addFlashAttribute("toastMessage", se.getMessage());
            redirectAttributes.addFlashAttribute("toastType", "failed");
            return "redirect:/dosen/";
        } catch (Exception e) {
            System.out.println("Exception : " + e.getMessage());
            redirectAttributes.addFlashAttribute("toastMessage", PESAN_SERVER);
            redirectAttributes.addFlashAttribute("toastType", "failed");
            return "redirect:/dosen/";
        }

        return "dosen/edit";
    }

    // Mengubah data dosen
    @PostMapping("/update")
    public String updateDosen(@ModelAttribute Dosen dosen, RedirectAttributes redirectAttributes) {
        Status status = new Status();

        try {
            status = dosenProcess.updateDosen(dosen);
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

        return "redirect:/dosen/";
    }

    // Menghapus data dosen
    @PostMapping("/delete")
    public String deleteDosenById(@ModelAttribute Dosen dosen, RedirectAttributes redirectAttributes) {
        Status status = new Status();

        try {
            status = dosenProcess.deleteDosenById(dosen.getNidn());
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

        return "redirect:/dosen/";
    }
}
