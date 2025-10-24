package system_api.model.produto;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Receita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // O Produto que esta receita produz (ex: Pão Francês)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produto_final_id", nullable = false, unique = true)
    private Produto produtoFinal;

    @OneToMany(mappedBy = "receita", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Ingrediente> ingredientes = new ArrayList<>();

    public void addIngrediente(Ingrediente ingrediente) {
        ingredientes.add(ingrediente);
        ingrediente.setReceita(this);
    }
}
