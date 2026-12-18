package com.srss.frontendmahasiswa.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // Halaman awal langsung diarahkan ke data mahasiswa
    @GetMapping("/")
    public String home() {
        return "redirect:/mahasiswa/";
    }
}
