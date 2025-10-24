package system_api.service.produto;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import system_api.dto.AlertaEstoqueDTO;
import system_api.exception.BusinessException;
import system_api.exception.ResourceNotFoundException;
import system_api.model.produto.Ingrediente;
import system_api.model.produto.Produto;
import system_api.model.produto.Receita;
import system_api.repository.produto.ProdutoRepository;
import system_api.service.AuditService;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Stream;

/**
 * Serviço (Módulo 3)
 * Serviço centralizado para manipulação de estoque.
 * Usado por VendaService e ProducaoService.
 */
@Service
@RequiredArgsConstructor
public class EstoqueService {

    private final ProdutoRepository produtoRepository;
    private final AuditService auditService; // Para log de entradas/perdas

    /**
     * Dá baixa no estoque de um produto.
     * Usado pelo VendaService.
     * @return O Produto com estoque atualizado.
     */
    @Transactional
    public Produto darBaixa(Long produtoId, double quantidade) {
        if (quantidade <= 0) {
            throw new BusinessException("Quantidade da baixa deve ser positiva.");
        }

        Produto produto = findProdutoById(produtoId);

        if (produto.getEstoqueAtual() < quantidade) {
            throw new BusinessException("Estoque insuficiente para o produto: " + produto.getNome() +
                    ". Atual: " + produto.getEstoqueAtual() + ", Solicitado: " + quantidade);
        }

        produto.setEstoqueAtual(produto.getEstoqueAtual() - quantidade);
        return produtoRepository.save(produto);
    }

    /**
     * Estorna (adiciona) estoque de um produto.
     * Usado pelo VendaService ao cancelar uma venda.
     */
    @Transactional
    public Produto estornar(Long produtoId, double quantidade) {
        if (quantidade <= 0) {
            throw new BusinessException("Quantidade do estorno deve ser positiva.");
        }
        Produto produto = findProdutoById(produtoId);
        produto.setEstoqueAtual(produto.getEstoqueAtual() + quantidade);
        return produtoRepository.save(produto);
    }

    /**
     * Dá entrada (adiciona) estoque de um produto.
     * Usado por ProducaoService (produto final) e EstoqueController (entrada manual).
     */
    @Transactional
    public Produto darEntrada(Long produtoId, double quantidade, String username) {
        if (quantidade <= 0) {
            throw new BusinessException("Quantidade da entrada deve ser positiva.");
        }
        Produto produto = findProdutoById(produtoId);
        produto.setEstoqueAtual(produto.getEstoqueAtual() + quantidade);

        auditService.logAction(username, "Deu entrada de " + quantidade + " " + produto.getUnidadeMedida() +
                " no produto: " + produto.getNome());

        return produtoRepository.save(produto);
    }

    /**
     * Registra uma perda (baixa) de estoque.
     * Usado pelo EstoqueController.
     */
    @Transactional
    public Produto registrarPerda(Long produtoId, double quantidade, String username) {
        if (quantidade <= 0) {
            throw new BusinessException("Quantidade da perda deve ser positiva.");
        }
        Produto produto = findProdutoById(produtoId);

        if (produto.getEstoqueAtual() < quantidade) {
            throw new BusinessException("Estoque insuficiente para registrar perda: " + produto.getNome() +
                    ". Atual: " + produto.getEstoqueAtual() + ", Perda: " + quantidade);
        }

        produto.setEstoqueAtual(produto.getEstoqueAtual() - quantidade);

        auditService.logAction(username, "Registrou perda de " + quantidade + " " + produto.getUnidadeMedida() +
                " do produto: " + produto.getNome());

        return produtoRepository.save(produto);
    }

    /**
     * Dá baixa nos insumos (ingredientes) de uma receita.
     * Usado pelo ProducaoService.
     */
    @Transactional
    public void darBaixaInsumos(Receita receita, double quantidadeProduzir) {
        for (Ingrediente ingrediente : receita.getIngredientes()) {
            double quantidadeNecessaria = ingrediente.getQuantidadeNecessaria() * quantidadeProduzir;
            // Chama o método de baixa para cada insumo
            darBaixa(ingrediente.getInsumo().getId(), quantidadeNecessaria);
        }
    }

    /**
     * Busca os alertas de estoque (baixo estoque e validade próxima).
     */
    public AlertaEstoqueDTO getAlertasEstoque() {
        List<Produto> estoqueBaixo = produtoRepository.findProdutosComEstoqueBaixo();

        // Alerta para produtos que vencem nos próximos 7 dias ou já venceram
        List<Produto> validadeProxima = produtoRepository.findByDataValidadeBefore(LocalDate.now().plusDays(7));

        return new AlertaEstoqueDTO(estoqueBaixo, validadeProxima);
    }

    // Método utilitário
    private Produto findProdutoById(Long produtoId) {
        return produtoRepository.findById(produtoId)
                .orElseThrow(() -> new ResourceNotFoundException("Produto", "id", produtoId));
    }
}