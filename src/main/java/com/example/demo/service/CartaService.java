package com.example.demo.service;

import com.example.demo.dto.CartaRequestDto;
import com.example.demo.dto.CartaResponseDto;
import com.example.demo.dto.RevisaoRequestDto;
import com.example.demo.exception.AcessoNegadoException;
import com.example.demo.exception.RecursoNaoEncontradoException;
import com.example.demo.mapper.CartaMapper;
import com.example.demo.model.Baralho;
import com.example.demo.model.Carta;
import com.example.demo.model.User;
import com.example.demo.repository.CartaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CartaService {

    private final CartaRepository cartaRepository;
    private final BaralhoService baralhoService;
    private final AuthService authService;
    private final CartaMapper cartaMapper;

    public CartaService(
            CartaRepository cartaRepository,
            BaralhoService baralhoService,
            AuthService authService,
            CartaMapper cartaMapper) {
        this.cartaRepository = cartaRepository;
        this.baralhoService = baralhoService;
        this.authService = authService;
        this.cartaMapper = cartaMapper;
    }

    public CartaResponseDto criar(CartaRequestDto dto) {
        Baralho baralho = baralhoService.buscarEValidarDono(dto.idBaralho());
        Carta carta = cartaMapper.toEntity(dto);
        carta.setBaralho(baralho);
        return cartaMapper.toDto(cartaRepository.save(carta));
    }

    public List<CartaResponseDto> listarPorBaralho(Long idBaralho, Integer pagina, Integer tamanho) {
        baralhoService.buscarEValidarDono(idBaralho);
        int tamanhoSeguro = Math.min(Math.max(tamanho, 1), 50);
        Pageable page = PageRequest.of(pagina, tamanhoSeguro);
        Page<Carta> lista = cartaRepository.findByBaralhoIdBaralho(idBaralho, page);
        return lista.stream().map(cartaMapper::toDto).toList();
    }

    public CartaResponseDto buscarPorId(Long idCarta) {
        return cartaMapper.toDto(buscarEValidarDonoCarta(idCarta));
    }

    public CartaResponseDto atualizar(Long idCarta, CartaRequestDto dto) {
        Carta carta = buscarEValidarDonoCarta(idCarta);
        Baralho novoBaralho = baralhoService.buscarEValidarDono(dto.idBaralho());
        carta.setPergunta(dto.pergunta());
        carta.setResposta(dto.resposta());
        carta.setDificuldade(dto.dificuldade());
        carta.setBaralho(novoBaralho);
        return cartaMapper.toDto(cartaRepository.save(carta));
    }

    public CartaResponseDto registrarRevisao(Long idCarta, RevisaoRequestDto dto) {
        Carta carta = buscarEValidarDonoCarta(idCarta);
        carta.setDificuldade(dto.dificuldade());
        carta.setDataUltimaRevisao(LocalDateTime.now());
        return cartaMapper.toDto(cartaRepository.save(carta));
    }

    public void deletar(Long idCarta) {
        Carta carta = buscarEValidarDonoCarta(idCarta);
        cartaRepository.delete(carta);
    }

    private Carta buscarEValidarDonoCarta(Long idCarta) {
        Carta carta = cartaRepository.findById(idCarta)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Carta não encontrada."));

        User usuarioLogado = authService.getUsuarioAutenticado();
        if (!carta.getBaralho().getUser().getIdUser().equals(usuarioLogado.getIdUser())) {
            throw new AcessoNegadoException("Você não tem permissão para acessar ou alterar esta carta.");
        }
        return carta;
    }
}