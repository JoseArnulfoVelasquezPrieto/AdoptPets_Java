package com.adoptpets.adoptpets.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PetViewController {

    @GetMapping("/pets")
    public String petsPage() {
        return "pets";
    }

    // 🔥 Ya NO debe existir @GetMapping("/adopcion") aquí
}