package com.wallace.financecontrol.service;

import com.wallace.financecontrol.dto.CategoriaRequestDTO;
import com.wallace.financecontrol.dto.CategoriaResponseDTO;
import com.wallace.financecontrol.entity.Categoria;
import com.wallace.financecontrol.exception.ResourceNotFoundException;
import com.wallace.financecontrol.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }

    public CategoriaResponseDTO salvar(CategoriaRequestDTO dto) {

        Categoria categoria = new Categoria();
        categoria.setNome(dto.nome());

        Categoria categoriaSalva = repository.save(categoria);

        return new CategoriaResponseDTO(
                categoriaSalva.getId(),
                categoriaSalva.getNome()
        );
    }

    public List<CategoriaResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(categoria -> new CategoriaResponseDTO(
                        categoria.getId(),
                        categoria.getNome()
                ))
                .toList();
    }

    public CategoriaResponseDTO buscarPorId(Long id) {

        Categoria categoria = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Categoria não encontrada"));

        return new CategoriaResponseDTO(
                categoria.getId(),
                categoria.getNome()
        );
    }
}