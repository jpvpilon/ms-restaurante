package com.github.jpvpilon.ms.restaurante.controller;

import com.github.jpvpilon.ms.restaurante.dto.RestauranteDTO;
import com.github.jpvpilon.ms.restaurante.entities.Restaurante;
import com.github.jpvpilon.ms.restaurante.service.RestauranteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/restaurante")
public class RestauranteController {

    @Autowired
    private RestauranteService restauranteService;

    @GetMapping
    public ResponseEntity<List<RestauranteDTO>> getAllRestaurantes() {

        List<RestauranteDTO> list = restauranteService.findAllRestaurantes();

        return ResponseEntity.ok(list);
    }
}
