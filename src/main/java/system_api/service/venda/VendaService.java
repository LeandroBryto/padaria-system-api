package system_api.service.venda;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import system_api.dto.CreateVendaDTO;
import system_api.enums.venda.VendaStatus;
import system_api.exception.BusinessException;
import system_api.exception.ResourceNotFoundException;
import system_api.model.UsuarioPadaria;
import system_api.model.cliente.Cliente;
import system_api.model.produto.Produto;
import system_api.model.venda.Pagamento;
import system_api.model.venda.Venda;
import system_api.model.venda.VendaItem;
import system_api.repository.UsuarioPadariaRepository;
import system_api.repository.cliente.ClienteRepository;
import system_api.repository.venda.VendaRepository;
import system_api.service.AuditService;
import system_api.service.produto.EstoqueService;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Serviço (Módulo 1)
 * Contém a lógica de negócio para o Ponto de Venda (PDV).
 */
@Service
@RequiredArgsConstructor
public class VendaService {

    private final VendaRepository vendaRepository;
    private final UsuarioPadariaRepository usuarioRepository;
    private final ClienteRepository clienteRepository;
    private final EstoqueService estoqueService; // Usa o serviço de estoque
    private final AuditService auditService;

    /**
     * Registra uma nova venda.
     * Esta é uma operação transacional.
     */
    @Transactional
    public Venda createVenda(CreateVendaDTO dto, String usernameCaixa) {

        // 1. Busca o usuário do caixa
        UsuarioPadaria caixa = usuarioRepository.findByUsername(usernameCaixa)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário Caixa", "username", usernameCaixa));

        Venda venda = new Venda();
        venda.setCaixa(caixa);
        venda.setStatus(VendaStatus.CONCLUIDA);

        // 2. Associa o cliente (se informado)
        if (dto.clienteId() != null) {
            Cliente cliente = clienteRepository.findById(dto.clienteId())
                    .orElseThrow(() -> new ResourceNotFoundException("Cliente", "id", dto.clienteId()));
            venda.setCliente(cliente);
        }

        BigDecimal totalVenda = BigDecimal.ZERO;

        // 3. Processa os itens da venda
        for (CreateVendaDTO.ItemVendaDTO itemDTO : dto.itens()) {
            // Busca o produto e dá baixa no estoque
            Produto produto = estoqueService.darBaixa(itemDTO.produtoId(), itemDTO.quantidade());

            // Adiciona o item à venda
            VendaItem item = new VendaItem(venda, produto, itemDTO.quantidade());
            venda.addItem(item);

            totalVenda = totalVenda.add(item.getSubtotal());
        }

        venda.setTotal(totalVenda.setScale(2, RoundingMode.HALF_UP));

        // 4. Processa os pagamentos
        BigDecimal totalPago = BigDecimal.ZERO;
        for (CreateVendaDTO.PagamentoDTO pagDTO : dto.pagamentos()) {
            Pagamento pagamento = new Pagamento(venda, pagDTO.forma(), pagDTO.valor());
            venda.addPagamento(pagamento);
            totalPago = totalPago.add(pagDTO.valor());
        }

        // 5. Valida se o total pago bate com o total da venda
        // (Permite uma pequena tolerância para arredondamento)
        if (totalPago.setScale(2, RoundingMode.HALF_UP).compareTo(venda.getTotal()) != 0) {
            throw new BusinessException(String.format(
                    "Total pago (R$ %.2f) não confere com o total da venda (R$ %.2f).",
                    totalPago, venda.getTotal()
            ));
        }

        // 6. Salva a venda (e os itens/pagamentos em cascata)
        Venda vendaSalva = vendaRepository.save(venda);

        auditService.logAction(usernameCaixa, "Registrou Venda ID: " + vendaSalva.getId());
        return vendaSalva;
    }

    /**
     * Cancela uma venda existente.
     * Esta operação estorna o estoque.
     */
    @Transactional
    public Venda cancelarVenda(Long vendaId, String usernameGerente) {
        Venda venda = vendaRepository.findById(vendaId)
                .orElseThrow(() -> new ResourceNotFoundException("Venda", "id", vendaId));

        if (venda.getStatus() == VendaStatus.CANCELADA) {
            throw new BusinessException("A Venda ID " + vendaId + " já está cancelada.");
        }

        // 1. Estorna o estoque dos itens
        for (VendaItem item : venda.getItens()) {
            estoqueService.estornar(item.getProduto().getId(), item.getQuantidade());
        }

        // 2. Marca a venda como cancelada
        venda.setStatus(VendaStatus.CANCELADA);

        // 3. Salva a alteração
        Venda vendaCancelada = vendaRepository.save(venda);

        // 4. Registra na auditoria
        auditService.logAction(usernameGerente, "Cancelou Venda ID: " + vendaId);
        return vendaCancelada;
    }
}