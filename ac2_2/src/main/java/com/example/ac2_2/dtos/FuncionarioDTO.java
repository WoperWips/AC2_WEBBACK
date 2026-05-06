package com.example.ac2_2.dtos;

import lombok.Data;

@Data
public class FuncionarioDTO {
    private String nome;
    private Integer idSetor; // Vinculamos pelo ID para simplificar o JSON de entrada
}