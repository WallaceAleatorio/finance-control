package com.wallace.financecontrol.dto;

import java.math.BigDecimal;

public record ReceitaResponseDTO(
        Long id,
        String descricao,
        BigDecimal valor
) {
}