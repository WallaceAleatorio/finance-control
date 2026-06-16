package com.wallace.financecontrol.controller;

import com.wallace.financecontrol.dto.CategoriaRequestDTO;
import com.wallace.financecontrol.dto.CategoriaResponseDTO;
import com.wallace.financecontrol.service.CategoriaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService service;

    public CategoriaController(CategoriaService service) {
        this.service = service;
    }

    @PostMapping
    public CategoriaResponseDTO salvar(@RequestBody CategoriaRequestDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping
    public List<CategoriaResponseDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public CategoriaResponseDTO buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }
}