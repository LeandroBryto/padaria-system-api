package system_api.model.venda;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import system_api.enums.venda.FormaPagamento;

import java.math.BigDecimal;

/**
 * Entidade (Módulo 1)
 * Registra os pagamentos (pode ser mais de um) associados a uma Venda.
 */
@Entity
@Data
@NoArgsConstructor
public class Pagamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "venda_id", nullable = false)
    private Venda venda;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FormaPagamento forma;

    @Column(nullable = false)
    private BigDecimal valor;

    public Pagamento(Venda venda, FormaPagamento forma, BigDecimal valor) {
        this.venda = venda;
        this.forma = forma;
        this.valor = valor;
    }
}
