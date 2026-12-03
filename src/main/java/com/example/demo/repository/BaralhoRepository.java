package com.example.demo.repository;

import com.example.demo.model.Baralho;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface BaralhoRepository extends JpaRepository<Baralho, Long>, JpaSpecificationExecutor<Baralho> {
}