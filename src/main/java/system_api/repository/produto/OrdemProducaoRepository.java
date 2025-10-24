package system_api.repository.produto;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import system_api.model.produto.OrdemProducao;

@Repository
public interface OrdemProducaoRepository extends JpaRepository<OrdemProducao, Long> {
}
