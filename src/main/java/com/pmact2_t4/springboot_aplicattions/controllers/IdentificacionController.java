package com.pmact2_t4.springboot_aplicattions.controllers;
import java.util.HashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class IdentificacionController {

    @GetMapping("/identificacion")

  public String identificacion() {
        return "Proyecto de PMAact1_t4 - Instancia corriendo en puerto 8083";
    }

      @GetMapping("/datos_personales")
public Map<String, String> datos_personales() {
    Map<String, String> datos = new HashMap<>();
    datos.put("telefono", "9518737324");
    datos.put("tipo_sangre", "O+");
    datos.put("edad", "21");
    datos.put("nacimiento", "13 de noviembre de 2004");
    return datos;
}
}