package system_api.model.produto;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidade (Módulo 3)
 * Item de uma Receita (ex: 1kg de Farinha).
 */
@Entity
@Data
@NoArgsConstructor
public class Ingrediente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "receita_id", nullable = false)
    private Receita receita;

    // O Produto que é o insumo (ex: Farinha de Trigo)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "insumo_id", nullable = false)
    private Produto insumo;

    @Column(nullable = false)
    private double quantidadeNecessaria; // Ex: 0.5 (kg)
}
