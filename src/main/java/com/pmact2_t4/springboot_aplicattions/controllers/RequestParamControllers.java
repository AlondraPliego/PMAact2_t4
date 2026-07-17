package com.pmact2_t4.springboot_aplicattions.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/parametros") //Ruta de los metodos de todos los metodos de la clase
public class RequestParamControllers {

    @GetMapping("/detalle")
    public ParametroDTO detalle(@RequestParam(required=false, defaultValue="Saludos a todos") String informacion) {
        ParametroDTO parametro1 = new ParametroDTO();
        parametro1.setInformación(informacion);
        return parametro1;
    }
    
}
