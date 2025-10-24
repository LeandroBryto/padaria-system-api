package system_api.service.cliente;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import system_api.enums.venda.VendaStatus;
import system_api.exception.ResourceNotFoundException;
import system_api.model.cliente.Cliente;
import system_api.model.venda.Venda;
import system_api.repository.cliente.ClienteRepository;
import system_api.repository.venda.VendaRepository;

import java.util.List;

/**
 * Serviço (Módulo 5)
 * CRUD de Clientes e busca de histórico.
 */
@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final VendaRepository vendaRepository;

    public Cliente create(Cliente cliente) {
        cliente.setId(null);
        return clienteRepository.save(cliente);
    }

    public Cliente findById(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente", "id", id));
    }

    public List<Cliente> findAll() {
        return clienteRepository.findAll();
    }

    public Cliente update(Long id, Cliente clienteDetails) {
        Cliente cliente = findById(id);
        cliente.setNome(clienteDetails.getNome());
        cliente.setCpf(clienteDetails.getCpf());
        cliente.setTelefone(clienteDetails.getTelefone());
        cliente.setEmail(clienteDetails.getEmail());
        return clienteRepository.save(cliente);
    }

    public void delete(Long id) {
        Cliente cliente = findById(id);
        // TODO: Verificar se cliente tem vendas antes de excluir? Ou anonimizar?
        clienteRepository.delete(cliente);
    }

    /**
     * (Bônus) Busca o histórico de compras concluídas de um cliente.
     */
    public List<Venda> getHistoricoCompras(Long clienteId) {
        if (!clienteRepository.existsById(clienteId)) {
            throw new ResourceNotFoundException("Cliente", "id", clienteId);
        }

        return vendaRepository.findByClienteIdAndStatus(clienteId, VendaStatus.CONCLUIDA);
    }
}

