package com.pmact2_t4.springboot_aplicattions.controllers;
import java.util.HashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmploRestController {

    @GetMapping("/detalles_info2")

  public Map<String, Object> detalles_info2() {
    Map<String, Object> respuesta = new HashMap<>();
     respuesta.put("Titulo", "Servidor en linea");
      respuesta.put("Servidor", "PMAact1_t4");
      respuesta.put("IP", "192.168.1.1");
    return respuesta;
  }
}
