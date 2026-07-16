package com.pmact2_t4.springboot_aplicattions.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class VistaController {

    @GetMapping("/index")
    public String inicio() {
        return "index";
    }
}