package com.pmact2_t4.springboot_aplicattions.controllers;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.pmact2_t4.springboot_aplicattions.models.empleados;

@Controller
public class EjemploController {

    @GetMapping("/detalles_info")
//DTO 
  public String info(Model model){
    empleados empleado1 = new empleados("Alondra", "Pliego", 
                          null, "Diseñadora de UX", 25, 951873732, 001);
                          model.addAttribute("Empleado", empleado1);
    return "detalles_info";
  }

@ModelAttribute("empleados")
  public List<empleados> ListaEmpleados(){
    return Arrays.asList(
        new empleados("Monserrat", "Pliego", "Calle Libres 1", 
        "Gefe de Cocina", 23, 951873732, 002),
        new empleados("María", "Perez", "Calle segunda no.2",
          "Secretaria", 20, 123654987, 02),
          new empleados("María", "Perez", "Calle segunda no.2", "Secretaria", 20, 123654987, 02),
          new empleados("Juan", "Rodriguez", "Calle primera no.1", "Gerente", 35, 123456789, 01),
          new empleados("Luis", "Martínez", "Calle tercera no.3", "Contador", 28, 987654321, 03),
          new empleados("Ana", "González", "Avenida central no.4", "Diseñadora", 30, 456789123, 04),
          new empleados("Pedro", "Sánchez", "Boulevard no.5", "Analista", 25, 789123456, 05)
    );
  }
}