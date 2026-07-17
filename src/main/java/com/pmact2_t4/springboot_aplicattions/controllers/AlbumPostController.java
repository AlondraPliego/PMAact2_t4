package com.pmact2_t4.springboot_aplicattions.controllers;

import com.pmact2_t4.springboot_aplicattions.models.dto.AlbumDTO;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/albumes")
public class AlbumPostController {

    @PostMapping("/solicitud")
    public AlbumDTO crearAlbum(@RequestBody AlbumDTO album) {
        return album;
    }
}