package system_api.service.cardapio;

import org.springframework.stereotype.Service;

@Service
@Deprecated // TODO: Implementar futuramente
public class CardapioDigitalService {

    public String receberPedidoOnline(Object pedidoDTO) {
        // Lógica para receber um pedido do app/site
        System.out.println("Recebido pedido online: " + pedidoDTO.toString());
        return "Pedido recebido com sucesso. Status: EM_PREPARACAO";
    }
}
