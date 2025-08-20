package com.victor.library.library2.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AutorDTO {

    private Long id;

    @NotBlank(message = "O nome do autor é obrigatório.")
    private String nome;

    @NotBlank(message = "A nacionalidade é obrigatória.")
    private String nacionalidade;

}
