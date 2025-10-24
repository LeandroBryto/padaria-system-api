package system_api.model.produto;


import jakarta.persistence.*;
import lombok.Data;
import system_api.enums.produto.ProducaoStatus;
import system_api.model.UsuarioPadaria;

import java.time.LocalDateTime;

/**
 * Entidade (Módulo 3)
 * Ordem de produção (ex: produzir 500 pães).
 */
@Entity
@Data
public class OrdemProducao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // A receita a ser executada (ex: Receita do Pão Francês)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "receita_id", nullable = false)
    private Receita receita;

    // Quantidade do produto final (ex: 500 unidades de pão)
    @Column(nullable = false)
    private double quantidadeProduzir;

    @Column(nullable = false)
    private LocalDateTime dataMeta; // Ex: 06:00 da manhã

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProducaoStatus status = ProducaoStatus.PENDENTE;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "padeiro_user_id")
    private UsuarioPadaria padeiro;
}