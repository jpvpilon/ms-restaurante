package com.github.jpvpilon.ms.restaurante.repository;

import com.github.jpvpilon.ms.restaurante.entities.Restaurante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestauranteRepository extends JpaRepository<Restaurante, Long> {
}
