package system_api.model.conta;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import system_api.enums.conta.ContaStatus;
import system_api.model.fornecedor.Fornecedor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Entidade (Módulo 4)
 * Representa uma conta a pagar (despesa).
 */
@Entity
@Data
public class ContaPagar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Descrição é obrigatória")
    @Column(nullable = false)
    private String descricao;

    @NotNull
    @DecimalMin("0.01")
    @Column(nullable = false)
    private BigDecimal valor;

    @NotNull
    @FutureOrPresent
    private LocalDate dataVencimento;

    private LocalDate dataPagamento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fornecedor_id")
    private Fornecedor fornecedor;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ContaStatus status = ContaStatus.PENDENTE;
}
