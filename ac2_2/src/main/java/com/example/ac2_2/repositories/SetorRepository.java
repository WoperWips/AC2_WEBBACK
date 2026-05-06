package com.example.ac2_2.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.ac2_2.models.Setor;

public interface SetorRepository extends JpaRepository<Setor, Integer> {
    // d. Listar setores com funcionários
    @Query("SELECT DISTINCT s FROM Setor s LEFT JOIN FETCH s.funcionarios")
    List<Setor> findAllWithFuncionarios();
}