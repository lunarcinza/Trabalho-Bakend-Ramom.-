package com.example.demo.mapper;

import com.example.demo.dto.BaralhoRequestDto;
import com.example.demo.dto.BaralhoResponseDto;
import com.example.demo.model.Baralho;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Component
public class BaralhoMapper {

    public Baralho toEntity(BaralhoRequestDto dto) {
        Baralho baralho = new Baralho();
        baralho.setTitulo(dto.titulo());
        baralho.setDescricao(dto.descricao());
        baralho.setCategoria(dto.categoria());
        baralho.setDataCriacao(LocalDateTime.now());
        return baralho;
    }

    public BaralhoResponseDto toDto(Baralho entity) {
        return new BaralhoResponseDto(
                entity.getIdBaralho(),
                entity.getTitulo(),
                entity.getDescricao(),
                entity.getCategoria(),
                entity.getDataCriacao(),
                entity.getUser().getIdUser()
        );
    }
}