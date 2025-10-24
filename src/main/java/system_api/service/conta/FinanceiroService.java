package system_api.service.conta;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import system_api.dto.FluxoCaixaDTO;
import system_api.enums.conta.ContaStatus;
import system_api.enums.venda.VendaStatus;
import system_api.repository.conta.ContaPagarRepository;
import system_api.repository.venda.VendaRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Serviço (Módulo 4)
 * Lógica de negócio para o financeiro (Contas a Pagar, Fluxo de Caixa).
 */
@Service
@RequiredArgsConstructor
public class FinanceiroService {

    private final ContaPagarRepository contaPagarRepository;
    private final VendaRepository vendaRepository;

    public FluxoCaixaDTO getFluxoCaixa(LocalDate inicio, LocalDate fim) {

        // 1. Calcula o total de receitas (Vendas Concluídas)
        BigDecimal totalReceitas = vendaRepository.sumTotalVendasByPeriod(
                inicio.atStartOfDay(),
                fim.atTime(LocalTime.MAX),
                VendaStatus.CONCLUIDA
        );

        // 2. Calcula o total de despesas (Contas Pagas)
        BigDecimal totalDespesas = contaPagarRepository.sumTotalContasPagasByPeriod(
                inicio,
                fim,
                ContaStatus.PAGA
        );

        // 3. Calcula o saldo
        BigDecimal saldo = totalReceitas.subtract(totalDespesas);

        return new FluxoCaixaDTO(inicio, fim, totalReceitas, totalDespesas, saldo);
    }

}
