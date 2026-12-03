package com.example.demo.repository;

import com.example.demo.model.Carta;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartaRepository extends JpaRepository<Carta, Long> {
    Page<Carta> findByBaralhoIdBaralho(Long idBaralho, Pageable pageable);
}