package com.example.demo.mapper;

import com.example.demo.dto.CartaRequestDto;
import com.example.demo.dto.CartaResponseDto;
import com.example.demo.model.Carta;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Component
public class CartaMapper {

    public Carta toEntity(CartaRequestDto dto) {
        Carta carta = new Carta();
        carta.setPergunta(dto.pergunta());
        carta.setResposta(dto.resposta());
        carta.setDificuldade(dto.dificuldade());
        carta.setDataCriacaoCarta(LocalDateTime.now());
        return carta;
    }

    public CartaResponseDto toDto(Carta entity) {
        return new CartaResponseDto(
                entity.getIdCarta(),
                entity.getPergunta(),
                entity.getResposta(),
                entity.getDataCriacaoCarta(),
                entity.getDataUltimaRevisao(),
                entity.getDificuldade(),
                entity.getBaralho().getIdBaralho()
        );
    }
}