package system_api.repository.produto;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import system_api.model.produto.Produto;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    /**
     * Busca produtos que estão com estoque abaixo ou igual ao mínimo.
     */
    @Query("SELECT p FROM Produto p WHERE p.estoqueAtual <= p.estoqueMinimo")
    List<Produto> findProdutosComEstoqueBaixo();

    /**
     * Busca produtos com data de validade próxima ou vencida.
     */
    List<Produto> findByDataValidadeBefore(LocalDate data);
}
