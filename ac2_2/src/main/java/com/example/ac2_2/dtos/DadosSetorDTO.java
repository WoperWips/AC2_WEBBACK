package com.example.ac2_2.dtos;

import java.util.List;

import com.example.ac2_2.models.Setor;

import lombok.Data;

@Data
public class DadosSetorDTO {
    private Integer id;
    private String nome;
    private List<FuncionarioResumoDTO> funcionarios;

    public DadosSetorDTO(Setor setor) {
        this.id = setor.getId();
        this.nome = setor.getNome();
        this.funcionarios = setor.getFuncionarios().stream()
            .map(f -> new FuncionarioResumoDTO(f.getId(), f.getNome()))
            .toList();
    }
}