package system_api.model.venda;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import system_api.model.produto.Produto;

import java.math.BigDecimal;

/**
 * Entidade (Módulo 1)
 * Representa um item dentro de uma Venda.
 */
@Entity
@Data
@NoArgsConstructor
public class VendaItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "venda_id", nullable = false)
    private Venda venda;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produto_id", nullable = false)
    private Produto produto;

    @Column(nullable = false)
    private double quantidade; // Pode ser unidade (ex: 2) ou peso (ex: 0.350)

    @Column(nullable = false)
    private BigDecimal precoUnitario; // Preço no momento da venda

    private BigDecimal subtotal; // quantidade * precoUnitario

    public VendaItem(Venda venda, Produto produto, double quantidade) {
        this.venda = venda;
        this.produto = produto;
        this.quantidade = quantidade;
        this.precoUnitario = produto.getPrecoVenda();
        this.subtotal = this.precoUnitario.multiply(BigDecimal.valueOf(quantidade));
    }
}
