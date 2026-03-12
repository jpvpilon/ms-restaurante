package com.github.jpvpilon.ms.restaurante.service;

import com.github.jpvpilon.ms.restaurante.dto.RestauranteDTO;
import com.github.jpvpilon.ms.restaurante.entities.Restaurante;
import com.github.jpvpilon.ms.restaurante.repository.RestauranteRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RestauranteService {

    @Autowired
    private RestauranteRepository restauranteRepository;

    @Transactional(readOnly = true)
    public List<RestauranteDTO> findAllRestaurantes() {

        List<Restaurante> restaurantes = restauranteRepository.findAll();

        return restaurantes.stream().map(RestauranteDTO::new).toList();
    }
}
