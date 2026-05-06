package com.example.ac2_2.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ac2_2.dtos.DadosProjetoDTO;
import com.example.ac2_2.dtos.ProjetoDTO;
import com.example.ac2_2.models.Funcionario;
import com.example.ac2_2.models.Projeto;
import com.example.ac2_2.repositories.FuncionarioRepository;
import com.example.ac2_2.repositories.ProjetoRepository;

@RestController
@RequestMapping("/projetos")
public class ProjetoController {
    @Autowired private ProjetoRepository repository;
    @Autowired private FuncionarioRepository funcRepository;

    @PostMapping
    public void adicionar(@RequestBody ProjetoDTO dto) {
        Projeto p = new Projeto();
        p.setDescricao(dto.getDescricao());
        p.setDataInicio(dto.getDataInicio());
        p.setDataFim(dto.getDataFim());
        repository.save(p);
    }

    @GetMapping("/{id}")
    public DadosProjetoDTO buscarProjetoPorId(@PathVariable Integer id) {
        Projeto p = repository.findById(id).orElseThrow();
        return new DadosProjetoDTO(p); // Converte para DTO incluindo lista de funcionários
    }

    @PostMapping("/{idProjeto}/vincular/{idFuncionario}")
    public void vincularFuncionario(@PathVariable Integer idProjeto, @PathVariable Integer idFuncionario) {
        Projeto p = repository.findById(idProjeto).orElseThrow();
        Funcionario f = funcRepository.findById(idFuncionario).orElseThrow();
        p.getFuncionarios().add(f);
        repository.save(p);
    }
    
    @GetMapping
    public List<Projeto> listarTodos() {
        return repository.findAll();
    }
}