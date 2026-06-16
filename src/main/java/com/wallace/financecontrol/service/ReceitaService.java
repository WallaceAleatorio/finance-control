package com.wallace.financecontrol.service;

import com.wallace.financecontrol.dto.ReceitaRequestDTO;
import com.wallace.financecontrol.dto.ReceitaResponseDTO;
import com.wallace.financecontrol.entity.Receita;
import com.wallace.financecontrol.exception.ResourceNotFoundException;
import com.wallace.financecontrol.repository.ReceitaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReceitaService {

    private final ReceitaRepository repository;

    public ReceitaService(ReceitaRepository repository) {
        this.repository = repository;
    }

    public ReceitaResponseDTO salvar(ReceitaRequestDTO dto) {

        Receita receita = new Receita();
        receita.setDescricao(dto.descricao());
        receita.setValor(dto.valor());

        Receita receitaSalva = repository.save(receita);

        return new ReceitaResponseDTO(
                receitaSalva.getId(),
                receitaSalva.getDescricao(),
                receitaSalva.getValor()
        );
    }

    public List<ReceitaResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(receita -> new ReceitaResponseDTO(
                        receita.getId(),
                        receita.getDescricao(),
                        receita.getValor()
                ))
                .toList();
    }

    public ReceitaResponseDTO buscarPorId(Long id) {

        Receita receita = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Receita não encontrada"));

        return new ReceitaResponseDTO(
                receita.getId(),
                receita.getDescricao(),
                receita.getValor()
        );
    }
}