package com.pmact2_t4.springboot_aplicattions.controllers;

import com.pmact2_t4.springboot_aplicattions.models.dto.AlbumDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/albumes")
public class AlbumController {

    @Value("${app.nombre-proyecto}")
    private String nombreProyecto;
    private final List<AlbumDTO> albumes = new ArrayList<>();
    public AlbumController() {
        AlbumDTO a1 = new AlbumDTO();
    a1.setId(1);
    a1.setTitulo("Map of the Soul: 7");
    a1.setArtista("BTS");
    a1.setGenero("K-Pop");
    a1.setCancion_principal("ON");
    a1.setAnio(2020);
    a1.setNum_canciones(20);
    albumes.add(a1);

    AlbumDTO a2 = new AlbumDTO();
    a2.setId(2);
    a2.setTitulo("Love Yourself: Tear");
    a2.setArtista("BTS");
    a2.setGenero("Rap");
    a2.setCancion_principal("Fake Love");
    a2.setAnio(2018);
    a2.setNum_canciones(11);
    albumes.add(a2);

    AlbumDTO a3 = new AlbumDTO();
    a3.setId(3);
    a3.setTitulo("Proof");
    a3.setArtista("BTS");
    a3.setGenero("Pop");
    a3.setCancion_principal("Yet To Come");
    a3.setAnio(2022);
    a3.setNum_canciones(35);
    albumes.add(a3);
}

    @GetMapping("/lista")
    public String listarAlbumes(Model model) {
        model.addAttribute("albumes", albumes);
        model.addAttribute("nombreProyecto", nombreProyecto);
        return "albums/lista";
    }

    // @RequestParam: filtrar por género 
    @GetMapping("/filtrar")
    public String filtrarPorGenero(@RequestParam(required = false) String genero, Model model) {
        List<AlbumDTO> filtrados = new ArrayList<>();

        if (genero == null || genero.isBlank()) {
            filtrados = albumes;
        } else {
            for (AlbumDTO album : albumes) {
                if (album.getGenero().equalsIgnoreCase(genero)) {
                    filtrados.add(album);
                }
            }
        }

        model.addAttribute("albumes", filtrados);
        model.addAttribute("nombreProyecto", nombreProyecto);
        return "albums/lista";
    }

    // @PathVariable
    @GetMapping("/detalle/{id}")
    public String verDetalle(@PathVariable int id, Model model) {
        AlbumDTO album = albumes.stream()
                .filter(a -> a.getId() == id)
                .findFirst()
                .orElse(null);

        if (album == null) {
            model.addAttribute("error", "Álbum no encontrado");
            return "albums/lista";
        }

        model.addAttribute("album", album);
        model.addAttribute("nombreProyecto", nombreProyecto);
        return "albums/detalle";
    }

    @GetMapping("/añadir")
    public String mostrarFormulario(Model model) {
        model.addAttribute("album", new AlbumDTO());
        return "albums/formulario";
    }

    @PostMapping("/añadir")
    public String procesarFormulario(@ModelAttribute AlbumDTO album, Model model) {
        albumes.add(album); 
        model.addAttribute("album", new AlbumDTO()); 
        model.addAttribute("mensaje", "¡Álbum \"" + album.getTitulo() + "\" registrado correctamente!");
        return "albums/formulario";
    }
}