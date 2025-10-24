package system_api.service.produto;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import system_api.enums.produto.ProducaoStatus;
import system_api.exception.BusinessException;
import system_api.exception.ResourceNotFoundException;
import system_api.model.UsuarioPadaria;
import system_api.model.produto.OrdemProducao;
import system_api.model.produto.Receita;
import system_api.repository.UsuarioPadariaRepository;
import system_api.repository.produto.OrdemProducaoRepository;
import system_api.repository.produto.ReceitaRepository;
import system_api.service.AuditService;

import java.time.LocalDateTime;

/**
 * Serviço (Módulo 3)
 * Lógica de negócio para Ordens de Produção.
 */
@Service
@RequiredArgsConstructor
public class ProducaoService {

    private final OrdemProducaoRepository ordemProducaoRepository;
    private final ReceitaRepository receitaRepository;
    private final UsuarioPadariaRepository usuarioRepository;
    private final EstoqueService estoqueService;
    private final AuditService auditService;

    @Transactional
    public OrdemProducao criarOrdem(Long receitaId, double quantidadeProduzir, LocalDateTime dataMeta, String usernamePadeiro) {

        Receita receita = receitaRepository.findById(receitaId)
                .orElseThrow(() -> new ResourceNotFoundException("Receita", "id", receitaId));

        UsuarioPadaria padeiro = usuarioRepository.findByUsername(usernamePadeiro)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário", "username", usernamePadeiro));

        OrdemProducao ordem = new OrdemProducao();
        ordem.setReceita(receita);
        ordem.setQuantidadeProduzir(quantidadeProduzir);
        ordem.setDataMeta(dataMeta);
        ordem.setPadeiro(padeiro);
        ordem.setStatus(ProducaoStatus.PENDENTE); // Inicia como pendente

        OrdemProducao ordemSalva = ordemProducaoRepository.save(ordem);

        auditService.logAction(usernamePadeiro, "Criou Ordem de Produção ID: " + ordemSalva.getId() +
                " para " + quantidadeProduzir + "x " + receita.getProdutoFinal().getNome());

        return ordemSalva;
    }

    @Transactional
    public OrdemProducao concluirOrdem(Long ordemId, String username) {
        OrdemProducao ordem = ordemProducaoRepository.findById(ordemId)
                .orElseThrow(() -> new ResourceNotFoundException("Ordem de Produção", "id", ordemId));

        if (ordem.getStatus() == ProducaoStatus.CONCLUIDA) {
            throw new BusinessException("Ordem de Produção ID: " + ordemId + " já está concluída.");
        }

        // 1. Dar baixa no estoque dos insumos (ingredientes)
        estoqueService.darBaixaInsumos(ordem.getReceita(), ordem.getQuantidadeProduzir());

        // 2. Dar entrada no estoque do produto final
        Long produtoFinalId = ordem.getReceita().getProdutoFinal().getId();
        estoqueService.darEntrada(produtoFinalId, ordem.getQuantidadeProduzir(), username);

        // 3. Marca a ordem como concluída
        ordem.setStatus(ProducaoStatus.CONCLUIDA);

        auditService.logAction(username, "Concluiu Ordem de Produção ID: " + ordem.getId());

        return ordemProducaoRepository.save(ordem);
    }
}