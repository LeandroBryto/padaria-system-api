package system_api.repository.turno;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import system_api.model.turno.TurnoCaixa;

import java.util.Optional;

@Repository
public interface TurnoCaixaRepository extends JpaRepository<TurnoCaixa, Long> {

    /**
     * Busca o último turno aberto (sem data de fechamento) para um usuário específico.
     */
    Optional<TurnoCaixa> findFirstByCaixaUsernameAndDataFechamentoIsNullOrderByDataAberturaDesc(String username);
}
