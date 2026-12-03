package com.example.demo.service;

import com.example.demo.dto.BaralhoRequestDto;
import com.example.demo.dto.BaralhoResponseDto;
import com.example.demo.exception.AcessoNegadoException;
import com.example.demo.exception.RecursoNaoEncontradoException;
import com.example.demo.mapper.BaralhoMapper;
import com.example.demo.model.Baralho;
import com.example.demo.model.User;
import com.example.demo.repository.BaralhoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BaralhoService {

    private final BaralhoRepository baralhoRepository;
    private final BaralhoMapper baralhoMapper;
    private final AuthService authService;

    public BaralhoService(
            BaralhoRepository baralhoRepository,
            BaralhoMapper baralhoMapper,
            AuthService authService) {
        this.baralhoRepository = baralhoRepository;
        this.baralhoMapper = baralhoMapper;
        this.authService = authService;
    }

    public BaralhoResponseDto criar(BaralhoRequestDto dto) {
        User usuarioLogado = authService.getUsuarioAutenticado();
        Baralho baralho = baralhoMapper.toEntity(dto);
        baralho.setUser(usuarioLogado);
        return baralhoMapper.toDto(baralhoRepository.save(baralho));
    }

    public List<BaralhoResponseDto> listar(
            Integer pagina,
            Integer tamanho,
            List<String> ordenar,
            String categoria,
            String titulo) {

        User usuarioLogado = authService.getUsuarioAutenticado();
        int tamanhoSeguro = Math.min(Math.max(tamanho, 1), 50);

        List<String> camposValidos = ordenar == null
                ? List.of()
                : ordenar.stream().filter(c -> c != null && !c.isBlank()).toList();

        Sort sort = camposValidos.isEmpty()
                ? Sort.by("dataCriacao").descending()
                : Sort.by(camposValidos.toArray(String[]::new));

        Pageable page = PageRequest.of(pagina, tamanhoSeguro, sort);

        Specification<Baralho> spec = (root, query, cb) ->
                cb.equal(root.get("user").get("idUser"), usuarioLogado.getIdUser());

        if (categoria != null && !categoria.isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(cb.lower(root.get("categoria")), categoria.toLowerCase()));
        }
        if (titulo != null && !titulo.isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.like(cb.lower(root.get("titulo")), "%" + titulo.toLowerCase() + "%"));
        }

        Page<Baralho> lista = baralhoRepository.findAll(spec, page);
        return lista.stream().map(baralhoMapper::toDto).toList();
    }

    public BaralhoResponseDto buscarPorId(Long idBaralho) {
        Baralho baralho = buscarEValidarDono(idBaralho);
        return baralhoMapper.toDto(baralho);
    }

    public BaralhoResponseDto atualizar(Long idBaralho, BaralhoRequestDto dto) {
        Baralho baralho = buscarEValidarDono(idBaralho);
        baralho.setTitulo(dto.titulo());
        baralho.setDescricao(dto.descricao());
        baralho.setCategoria(dto.categoria());
        return baralhoMapper.toDto(baralhoRepository.save(baralho));
    }

    public void deletar(Long idBaralho) {
        Baralho baralho = buscarEValidarDono(idBaralho);
        baralhoRepository.delete(baralho);
    }

    public Baralho buscarEValidarDono(Long idBaralho) {
        Baralho baralho = baralhoRepository.findById(idBaralho)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Baralho não encontrado."));

        User usuarioLogado = authService.getUsuarioAutenticado();
        if (!baralho.getUser().getIdUser().equals(usuarioLogado.getIdUser())) {
            throw new AcessoNegadoException("Você não tem permissão para acessar ou alterar este baralho.");
        }
        return baralho;
    }
}