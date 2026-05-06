package com.example.ac2_2.repositories;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ac2_2.models.Projeto;

public interface ProjetoRepository extends JpaRepository<Projeto, Integer> {
    // a. Buscar projeto com lista de funcionários (usando EntityGraph para evitar Lazy Loading)
    @EntityGraph(attributePaths = {"funcionarios"})
    @Override
    Optional<Projeto> findById(Integer id);

    // b. Projetos com início no intervalo
    List<Projeto> findByDataInicioBetween(LocalDate inicio, LocalDate fim);

    // c. Projetos vinculados a um funcionário específico
    List<Projeto> findAllByFuncionarios_Id(Integer funcionarioId);
}