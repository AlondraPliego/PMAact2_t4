package com.pmact2_t4.springboot_aplicattions.controllers;
import java.util.HashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMethod;
import com.pmact2_t4.springboot_aplicattions.models.empleados;
import com.pmact2_t4.springboot_aplicattions.models.dto.ClaseDTO;

@RestController
@RequestMapping("/api")
public class EmploRestController {

    @GetMapping(path= "/detalles_info2")

  public ClaseDTO detalles_info2() {
         ClaseDTO usuario1 = new ClaseDTO();
         usuario1.setTitulo("Administrador");
         usuario1.setUsuario("PMAct2_t4");
    return usuario1;
  }
}
