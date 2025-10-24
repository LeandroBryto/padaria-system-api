package system_api.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;


public record AbrirCaixaDTO(
        @NotNull(message = "Valor de abertura (fundo de troco) é obrigatório.")
        @DecimalMin(value = "0.0", message = "Valor de abertura não pode ser negativo.")
        BigDecimal valorAbertura
) {}

