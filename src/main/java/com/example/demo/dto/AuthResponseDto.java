package com.example.demo.dto;

public record AuthResponseDto(
        Long idUser,
        String nome,
        String email,
        String tokenType,
        String accessToken,
        long expiresIn
) {}