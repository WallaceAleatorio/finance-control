package com.wallace.financecontrol.dto;

import java.math.BigDecimal;

public record ReceitaRequestDTO(
        String descricao,
        BigDecimal valor
) {
}