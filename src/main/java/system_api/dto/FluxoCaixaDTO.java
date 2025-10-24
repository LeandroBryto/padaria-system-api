package system_api.dto;


import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO (Módulo 4)
 * Resumo do Fluxo de Caixa.
 */
public record FluxoCaixaDTO(
        LocalDate dataInicio,
        LocalDate dataFim,
        BigDecimal totalReceitasVendas,
        BigDecimal totalDespesasPagas,
        BigDecimal saldo
) {}
