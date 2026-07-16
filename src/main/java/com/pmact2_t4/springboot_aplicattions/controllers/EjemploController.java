package com.pmact2_t4.springboot_aplicattions.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class EjemploController {

    @GetMapping("/detalles_info")

  public String info(Model model){
     model.addAttribute("Titulo", "Servidor en linea");
     model.addAttribute("Servidor", "PMAact1_t4");
     model.addAttribute("IP", "192.168.1.1");
    return "detalles_info";
  }
}
