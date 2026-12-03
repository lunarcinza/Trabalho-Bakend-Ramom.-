package com.example.demo.dto;

import java.time.LocalDateTime;

public record BaralhoResponseDto(
        Long idBaralho,
        String titulo,
        String descricao,
        String categoria,
        LocalDateTime dataCriacao,
        Long idUser
) {}