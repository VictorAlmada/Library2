package com.victor.library.library2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LivroDTO {

    private Long id;

    @NotBlank(message = "O título é obrigatório")
    private String titulo;

    @NotNull(message = "O ano é obrigatório")
    private Integer ano;

    @NotNull(message = "O autor é obrigatório")
    private Long autorId; // apenas o ID do autor no DTO

    private String autorNome; // nome do autor para exibição, não é obrigatório
}
