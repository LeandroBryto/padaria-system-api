package system_api.model.produto;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import system_api.enums.produto.UnidadeMedida;

import java.math.BigDecimal;
import java.time.LocalDate;


@Entity
@Data
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    @Column(nullable = false)
    private String nome;

    @Column(unique = true)
    private String codigoBarras;

    @NotNull
    @DecimalMin("0.01")
    @Column(nullable = false)
    private BigDecimal precoVenda;

    @NotNull
    @DecimalMin("0.00")
    @Column(nullable = false)
    private BigDecimal precoCusto;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UnidadeMedida unidadeMedida;

    @NotNull
    @Column(nullable = false)
    private double estoqueAtual = 0.0;

    @NotNull
    @Column(nullable = false)
    private double estoqueMinimo = 0.0;

    private LocalDate dataValidade;
}