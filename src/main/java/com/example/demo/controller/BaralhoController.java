package com.example.demo.controller;

import com.example.demo.dto.BaralhoRequestDto;
import com.example.demo.dto.BaralhoResponseDto;
import com.example.demo.service.BaralhoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/baralhos")
public class BaralhoController {

    private final BaralhoService baralhoService;

    public BaralhoController(BaralhoService baralhoService) {
        this.baralhoService = baralhoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BaralhoResponseDto criar(@RequestBody @Valid BaralhoRequestDto dto) {
        return baralhoService.criar(dto);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<BaralhoResponseDto> listar(
            @RequestParam(defaultValue = "0") Integer pagina,
            @RequestParam(defaultValue = "10") Integer tamanho,
            @RequestParam(required = false) List<String> ordenar,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String titulo) {
        return baralhoService.listar(pagina, tamanho, ordenar, categoria, titulo);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public BaralhoResponseDto buscarPorId(@PathVariable Long id) {
        return baralhoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public BaralhoResponseDto atualizar(@PathVariable Long id, @RequestBody @Valid BaralhoRequestDto dto) {
        return baralhoService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        baralhoService.deletar(id);
    }
}