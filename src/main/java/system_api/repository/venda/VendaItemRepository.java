package system_api.repository.venda;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import system_api.model.venda.VendaItem;

@Repository
public interface VendaItemRepository extends JpaRepository<VendaItem, Long> {
}