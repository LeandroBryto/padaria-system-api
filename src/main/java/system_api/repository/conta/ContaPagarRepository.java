package system_api.repository.conta;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import system_api.enums.conta.ContaStatus;
import system_api.model.conta.ContaPagar;

import java.math.BigDecimal;
import java.time.LocalDate;

@Repository
public interface ContaPagarRepository extends JpaRepository<ContaPagar, Long> {

    /**
     * Calcula o total de contas pagas em um período.
     * Usado pelo financeiro.
     */
    @Query("SELECT COALESCE(SUM(c.valor), 0) FROM ContaPagar c " +
            "WHERE c.status = :status " +
            "AND c.dataPagamento BETWEEN :inicio AND :fim")
    BigDecimal sumTotalContasPagasByPeriod(
            @Param("inicio") LocalDate inicio,
            @Param("fim") LocalDate fim,
            @Param("status") ContaStatus status
    );
}
