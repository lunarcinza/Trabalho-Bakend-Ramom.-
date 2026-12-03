package com.example.demo.dto;

import com.example.demo.model.Dificuldade;
import jakarta.validation.constraints.NotNull;

public record RevisaoRequestDto(
        @NotNull(message = "A dificuldade avaliada na revisão é obrigatória")
        Dificuldade dificuldade
) {}