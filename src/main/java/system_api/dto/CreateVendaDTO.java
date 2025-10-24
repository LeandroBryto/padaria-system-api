package system_api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import system_api.enums.venda.FormaPagamento;

import java.math.BigDecimal;
import java.util.List;

/**
 * DTO (Módulo 1)
 * Recebe os dados para criar uma nova venda.
 */
public record CreateVendaDTO(

        Long clienteId, // ID do cliente (opcional)

        @Valid
        @NotEmpty(message = "A venda deve ter pelo menos um item.")
        List<ItemVendaDTO> itens,

        @Valid
        @NotEmpty(message = "A venda deve ter pelo menos uma forma de pagamento.")
        List<PagamentoDTO> pagamentos
) {
    /**
     * DTO aninhado para os itens da venda.
     */
    public record ItemVendaDTO(
            @NotNull(message = "ID do produto não pode ser nulo.")
            Long produtoId,

            @DecimalMin(value = "0.001", message = "Quantidade deve ser positiva.")
            double quantidade // Para KG (balança) ou UN (código de barras)
    ) {}

    /**
     * DTO aninhado para os pagamentos.
     */
    public record PagamentoDTO(
            @NotNull(message = "Forma de pagamento não pode ser nula.")
            FormaPagamento forma,

            @NotNull
            @DecimalMin(value = "0.01", message = "Valor do pagamento deve ser positivo.")
            BigDecimal valor
    ) {}
}
