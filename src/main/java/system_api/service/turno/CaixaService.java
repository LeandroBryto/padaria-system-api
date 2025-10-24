package system_api.service.turno;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import system_api.dto.AbrirCaixaDTO;
import system_api.dto.FechamentoCaixaDTO;
import system_api.enums.venda.FormaPagamento;
import system_api.enums.venda.VendaStatus;
import system_api.exception.BusinessException;
import system_api.exception.ResourceNotFoundException;
import system_api.model.UsuarioPadaria;
import system_api.model.turno.TurnoCaixa;
import system_api.repository.UsuarioPadariaRepository;
import system_api.repository.turno.TurnoCaixaRepository;
import system_api.repository.venda.VendaRepository;
import system_api.service.AuditService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.EnumMap;
import java.util.Map;

/**
 * Serviço (Módulo 2)
 * Lógica de negócio para abertura e fechamento de caixa/turno.
 */
@Service
@RequiredArgsConstructor
public class CaixaService {

    private final TurnoCaixaRepository turnoCaixaRepository;
    private final UsuarioPadariaRepository usuarioRepository;
    private final VendaRepository vendaRepository;
    private final AuditService auditService;

    @Transactional
    public TurnoCaixa abrirTurno(AbrirCaixaDTO dto, String usernameCaixa) {
        // 1. Verifica se já existe um turno aberto para este usuário
        turnoCaixaRepository.findFirstByCaixaUsernameAndDataFechamentoIsNullOrderByDataAberturaDesc(usernameCaixa)
                .ifPresent(turno -> {
                    throw new BusinessException("O usuário " + usernameCaixa + " já possui um caixa aberto (Turno ID: " + turno.getId() + ").");
                });

        // 2. Busca o usuário
        UsuarioPadaria caixa = usuarioRepository.findByUsername(usernameCaixa)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário Caixa", "username", usernameCaixa));

        // 3. Cria e salva o novo turno
        TurnoCaixa novoTurno = new TurnoCaixa(caixa, dto.valorAbertura());
        TurnoCaixa turnoSalvo = turnoCaixaRepository.save(novoTurno);

        auditService.logAction(usernameCaixa, "Abriu Turno de Caixa ID: " + turnoSalvo.getId() + " com valor R$ " + dto.valorAbertura());
        return turnoSalvo;
    }

    @Transactional
    public FechamentoCaixaDTO fecharTurno(String usernameCaixa) {
        // 1. Busca o turno aberto
        TurnoCaixa turnoAberto = turnoCaixaRepository.findFirstByCaixaUsernameAndDataFechamentoIsNullOrderByDataAberturaDesc(usernameCaixa)
                .orElseThrow(() -> new BusinessException("Não há turno de caixa aberto para o usuário " + usernameCaixa + "."));

        LocalDateTime dataAbertura = turnoAberto.getDataAbertura();
        LocalDateTime dataFechamento = LocalDateTime.now();

        // 2. Calcula o total de vendas (concluídas) por forma de pagamento
        Map<FormaPagamento, BigDecimal> totaisPorForma = new EnumMap<>(FormaPagamento.class);
        BigDecimal totalVendas = BigDecimal.ZERO;

        for (FormaPagamento forma : FormaPagamento.values()) {
            BigDecimal totalForma = vendaRepository.sumTotalByFormaPagamento(
                    usernameCaixa,
                    dataAbertura,
                    dataFechamento,
                    forma,
                    VendaStatus.CONCLUIDA
            );
            totaisPorForma.put(forma, totalForma);
            totalVendas = totalVendas.add(totalForma);
        }

        // 3. Calcula o valor final
        BigDecimal valorFechadoCalculado = turnoAberto.getValorAbertura().add(totalVendas);

        // 4. Atualiza e fecha o turno
        turnoAberto.setDataFechamento(dataFechamento);
        turnoAberto.setValorFechadoCalculado(valorFechadoCalculado);
        turnoCaixaRepository.save(turnoAberto);

        // 5. Registra na auditoria
        auditService.logAction(usernameCaixa, "Fechou Turno de Caixa ID: " + turnoAberto.getId() + ". Total Vendas: R$ " + totalVendas);

        // 6. Retorna o DTO de resumo
        return FechamentoCaixaDTO.fromEntity(turnoAberto, totaisPorForma, totalVendas);
    }
}
