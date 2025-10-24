package system_api.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import system_api.model.cliente.Cliente;
import system_api.model.venda.Venda;
import system_api.service.cliente.ClienteService;

import java.util.List;

/**
 * Controller (Módulo 5)
 * Endpoints para CRUD de Clientes (CRM).
 * Acessível por Caixa, Gerente ou Administrador.
 */
@RestController
@RequestMapping("/api/clientes")
@PreAuthorize("hasAnyRole('ROLE_CAIXA', 'ROLE_GERENTE', 'ROLE_ADMINISTRADOR')")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @PostMapping
    public ResponseEntity<Cliente> createCliente(@Valid @RequestBody Cliente cliente) {
        return new ResponseEntity<>(clienteService.create(cliente), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> getClienteById(@PathVariable Long id) {
        return ResponseEntity.ok(clienteService.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<Cliente>> getAllClientes() {
        return ResponseEntity.ok(clienteService.findAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> updateCliente(@PathVariable Long id, @Valid @RequestBody Cliente cliente) {
        return ResponseEntity.ok(clienteService.update(id, cliente));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_GERENTE', 'ROLE_ADMINISTRADOR')") // Só gerentes podem excluir
    public ResponseEntity<Void> deleteCliente(@PathVariable Long id) {
        clienteService.delete(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * (Bônus) Retorna o histórico de compras do cliente.
     */
    @GetMapping("/{id}/historico")
    public ResponseEntity<List<Venda>> getHistoricoCliente(@PathVariable Long id) {
        // ATENÇÃO: Retorna a entidade Venda completa. Idealmente, usar um VendaDTO.
        return ResponseEntity.ok(clienteService.getHistoricoCompras(id));
    }
}

