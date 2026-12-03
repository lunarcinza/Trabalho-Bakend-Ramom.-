package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record BaralhoRequestDto(
        @NotBlank(message = "O título é obrigatório")
        @Size(max = 120)
        String titulo,

        @Size(max = 500)
        String descricao,

        @NotBlank(message = "A categoria é obrigatória")
        @Size(max = 60)
        String categoria
) {}