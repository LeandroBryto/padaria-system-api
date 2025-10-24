package system_api.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

/**
 * DTO (Módulo 3)
 * DTO para entrada manual ou perda de estoque.
 */
public record EntradaEstoqueDTO(
        @NotNull
        Long produtoId,

        @DecimalMin("0.001")
        double quantidade
) {}