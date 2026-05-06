package com.example.ac2_2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ac2_2.models.Funcionario;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Integer> {}
