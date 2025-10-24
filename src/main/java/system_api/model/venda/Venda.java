package system_api.model.venda;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import system_api.enums.venda.VendaStatus;
import system_api.model.UsuarioPadaria;
import system_api.model.cliente.Cliente;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidade (Módulo 1)
 * Representa uma transação de Venda (PDV).
 */
@Entity
@Data
@NoArgsConstructor
public class Venda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime timestamp = LocalDateTime.now();

    @Column(nullable = false)
    private BigDecimal total;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VendaStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "caixa_user_id", nullable = false)
    private UsuarioPadaria caixa; // Usuário do caixa que registrou a venda

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente; // Cliente (opcional, para CRM)

    @OneToMany(mappedBy = "venda", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<VendaItem> itens = new ArrayList<>();

    @OneToMany(mappedBy = "venda", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Pagamento> pagamentos = new ArrayList<>();

    public void addItem(VendaItem item) {
        itens.add(item);
        item.setVenda(this);
    }

    public void addPagamento(Pagamento pagamento) {
        pagamentos.add(pagamento);
        pagamento.setVenda(this);
    }
}