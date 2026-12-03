package com.example.demo.controller;

import com.example.demo.dto.CartaRequestDto;
import com.example.demo.dto.CartaResponseDto;
import com.example.demo.dto.RevisaoRequestDto;
import com.example.demo.service.CartaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cartas")
public class CartaController {

    private final CartaService cartaService;

    public CartaController(CartaService cartaService) {
        this.cartaService = cartaService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CartaResponseDto criar(@RequestBody @Valid CartaRequestDto dto) {
        return cartaService.criar(dto);
    }

    @GetMapping("/baralho/{idBaralho}")
    @ResponseStatus(HttpStatus.OK)
    public List<CartaResponseDto> listarPorBaralho(
            @PathVariable Long idBaralho,
            @RequestParam(defaultValue = "0") Integer pagina,
            @RequestParam(defaultValue = "10") Integer tamanho) {
        return cartaService.listarPorBaralho(idBaralho, pagina, tamanho);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public CartaResponseDto buscarPorId(@PathVariable Long id) {
        return cartaService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public CartaResponseDto atualizar(@PathVariable Long id, @RequestBody @Valid CartaRequestDto dto) {
        return cartaService.atualizar(id, dto);
    }

    @PostMapping("/{id}/revisoes")
    @ResponseStatus(HttpStatus.OK)
    public CartaResponseDto revisar(@PathVariable Long id, @RequestBody @Valid RevisaoRequestDto dto) {
        return cartaService.registrarRevisao(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        cartaService.deletar(id);
    }
}