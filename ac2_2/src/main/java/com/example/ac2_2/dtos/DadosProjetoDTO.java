package com.example.ac2_2.dtos;

import java.time.LocalDate;
import java.util.List;

import com.example.ac2_2.models.Projeto;

import lombok.Data;

@Data
public class DadosProjetoDTO {
    private Integer id;
    private String descricao;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private List<FuncionarioResumoDTO> funcionarios;

    public DadosProjetoDTO(Projeto projeto) {
        this.id = projeto.getId();
        this.descricao = projeto.getDescricao();
        this.dataInicio = projeto.getDataInicio();
        this.dataFim = projeto.getDataFim();
        this.funcionarios = projeto.getFuncionarios().stream()
            .map(f -> new FuncionarioResumoDTO(f.getId(), f.getNome()))
            .toList();
    }
}