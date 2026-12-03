package com.example.demo.dto;

import com.example.demo.model.Dificuldade;
import java.time.LocalDateTime;

public record CartaResponseDto(
        Long idCarta,
        String pergunta,
        String resposta,
        LocalDateTime dataCriacaoCarta,
        LocalDateTime dataUltimaRevisao,
        Dificuldade dificuldade,
        Long idBaralho
) {}