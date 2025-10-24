package system_api.repository.venda;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import system_api.enums.venda.FormaPagamento;
import system_api.enums.venda.VendaStatus;
import system_api.model.venda.Venda;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface VendaRepository extends JpaRepository<Venda, Long> {

    /**
     * Busca vendas de um cliente (para histórico).
     */
    List<Venda> findByClienteIdAndStatus(Long clienteId, VendaStatus status);

    /**
     * Calcula o total vendido (por forma de pagamento) em um período.
     * Usado para o fechamento de caixa.
     */
    @Query("SELECT COALESCE(SUM(p.valor), 0) FROM Pagamento p " +
            "JOIN p.venda v " +
            "WHERE v.status = :status " +
            "AND v.caixa.username = :username " +
            "AND v.timestamp BETWEEN :inicio AND :fim " +
            "AND p.forma = :forma")
    BigDecimal sumTotalByFormaPagamento(
            @Param("username") String username,
            @Param("inicio") LocalDateTime inicio,
            @Param("fim") LocalDateTime fim,
            @Param("forma") FormaPagamento forma,
            @Param("status") VendaStatus status
    );

    /**
     * Calcula o total de vendas (em R$) em um período.
     * Usado pelo financeiro.
     */
    @Query("SELECT COALESCE(SUM(v.total), 0) FROM Venda v " +
            "WHERE v.status = :status " +
            "AND v.timestamp BETWEEN :inicio AND :fim")
    BigDecimal sumTotalVendasByPeriod(
            @Param("inicio") LocalDateTime inicio,
            @Param("fim") LocalDateTime fim,
            @Param("status") VendaStatus status
    );
}
