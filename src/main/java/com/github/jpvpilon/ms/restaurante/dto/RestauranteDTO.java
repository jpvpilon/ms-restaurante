package com.github.jpvpilon.ms.restaurante.dto;

import com.github.jpvpilon.ms.restaurante.entities.Restaurante;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class RestauranteDTO {
    private long id;
    private String nome;
    private String endereco;
    private String cidade;
    private String uf;

    public RestauranteDTO(Restaurante restaurante) {
        id = restaurante.getId();
        nome = restaurante.getNome();
        endereco = restaurante.getEndereco();
        cidade = restaurante.getCidade();
        uf = restaurante.getUf();
    }
}
