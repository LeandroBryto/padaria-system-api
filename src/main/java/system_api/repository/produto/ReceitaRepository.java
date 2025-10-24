package system_api.repository.produto;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import system_api.model.produto.Receita;

@Repository
public interface ReceitaRepository extends JpaRepository<Receita, Long> {
}
