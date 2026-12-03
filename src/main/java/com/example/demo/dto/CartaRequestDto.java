package com.example.demo.dto;

import com.example.demo.model.Dificuldade;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CartaRequestDto(
        @NotBlank(message = "A pergunta é obrigatória")
        String pergunta,

        @NotBlank(message = "A resposta é obrigatória")
        String resposta,

        @NotNull(message = "A dificuldade é obrigatória")
        Dificuldade dificuldade,

        @NotNull(message = "O idBaralho é obrigatório")
        Long idBaralho
) {}