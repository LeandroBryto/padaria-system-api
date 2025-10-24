package system_api.dto;


import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import system_api.enums.produto.UnidadeMedida;
import system_api.model.produto.Produto;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO (Módulo 3)
 * DTO para CRUD de Produtos.
 */
public record ProdutoDTO(
        Long id,

        @NotBlank(message = "Nome é obrigatório")
        String nome,

        String codigoBarras,

        @NotNull(message = "Preço de venda é obrigatório")
        @DecimalMin("0.01")
        BigDecimal precoVenda,

        @NotNull(message = "Preço de custo é obrigatório")
        @DecimalMin("0.00")
        BigDecimal precoCusto,

        @NotNull(message = "Unidade de medida é obrigatória")
        UnidadeMedida unidadeMedida,

        @NotNull
        @DecimalMin("0.0")
        double estoqueAtual,

        @NotNull
        @DecimalMin("0.0")
        double estoqueMinimo,

        LocalDate dataValidade
) {
    public static ProdutoDTO fromEntity(Produto p) {
        return new ProdutoDTO(
                p.getId(), p.getNome(), p.getCodigoBarras(),
                p.getPrecoVenda(), p.getPrecoCusto(), p.getUnidadeMedida(),
                p.getEstoqueAtual(), p.getEstoqueMinimo(), p.getDataValidade()
        );
    }

    public Produto toEntity() {
        Produto p = new Produto();
        p.setId(this.id);
        p.setNome(this.nome);
        p.setCodigoBarras(this.codigoBarras);
        p.setPrecoVenda(this.precoVenda);
        p.setPrecoCusto(this.precoCusto);
        p.setUnidadeMedida(this.unidadeMedida);
        p.setEstoqueAtual(this.estoqueAtual);
        p.setEstoqueMinimo(this.estoqueMinimo);
        p.setDataValidade(this.dataValidade);
        return p;
    }
}