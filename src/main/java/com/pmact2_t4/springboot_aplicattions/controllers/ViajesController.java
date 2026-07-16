package com.pmact2_t4.springboot_aplicattions.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ViajesController {

    @GetMapping("/viajes")
public Viaje viajes() {
    return new Viaje("Australia", "Sydney", 10, 80000);
}

static class Viaje {
    public String pais;
    public String ciudad;
    public int dias;
    public double presupuesto;

    public Viaje(String pais, String ciudad, int dias, double presupuesto) {
        this.pais = pais;
        this.ciudad = ciudad;
        this.dias = dias;
        this.presupuesto = presupuesto;
    }
}
}
