package com.wallace.financecontrol.controller;

import com.wallace.financecontrol.dto.ReceitaRequestDTO;
import com.wallace.financecontrol.dto.ReceitaResponseDTO;
import com.wallace.financecontrol.service.ReceitaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/receitas")
public class ReceitaController {

    private final ReceitaService service;

    public ReceitaController(ReceitaService service) {
        this.service = service;
    }

    @PostMapping
    public ReceitaResponseDTO salvar(@RequestBody ReceitaRequestDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping
    public List<ReceitaResponseDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ReceitaResponseDTO buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }
}