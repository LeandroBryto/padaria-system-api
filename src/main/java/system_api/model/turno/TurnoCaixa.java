package system_api.model.turno;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import system_api.model.UsuarioPadaria;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidade (Módulo 2)
 * Representa um turno de caixa (abertura e fechamento).
 */
@Entity
@Data
@NoArgsConstructor
public class TurnoCaixa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "caixa_user_id", nullable = false)
    private UsuarioPadaria caixa;

    @Column(nullable = false)
    private LocalDateTime dataAbertura = LocalDateTime.now();

    private LocalDateTime dataFechamento;

    @Column(nullable = false)
    private BigDecimal valorAbertura; // Fundo de troco

    private BigDecimal valorFechadoCalculado; // (Vendas + Fundo de troco)

    public TurnoCaixa(UsuarioPadaria caixa, BigDecimal valorAbertura) {
        this.caixa = caixa;
        this.valorAbertura = valorAbertura;
    }
}