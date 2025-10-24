package system_api.dto;

import system_api.enums.venda.FormaPagamento;
import system_api.model.turno.TurnoCaixa;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * DTO (Módulo 2)
 * Resumo retornado ao fechar o caixa.
 */
public record FechamentoCaixaDTO(
        Long turnoId,
        String usernameCaixa,
        LocalDateTime dataAbertura,
        LocalDateTime dataFechamento,
        BigDecimal valorAbertura, // Fundo de troco
        Map<FormaPagamento, BigDecimal> totalPorFormaPagamento,
        BigDecimal totalVendas,
        BigDecimal valorFechadoCalculado // (Total Vendas + Abertura)
) {
    public static FechamentoCaixaDTO fromEntity(TurnoCaixa turno, Map<FormaPagamento, BigDecimal> totais, BigDecimal totalVendas) {
        return new FechamentoCaixaDTO(
                turno.getId(),
                turno.getCaixa().getUsername(),
                turno.getDataAbertura(),
                turno.getDataFechamento(),
                turno.getValorAbertura(),
                totais,
                totalVendas,
                turno.getValorFechadoCalculado()
        );
    }
}

