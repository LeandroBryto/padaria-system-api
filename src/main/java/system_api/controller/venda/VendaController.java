package system_api.controller.venda;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import system_api.dto.CreateVendaDTO;
import system_api.model.venda.Venda;
import system_api.service.venda.VendaService;

/**
 * Controller (Módulo 1)
 * Endpoints para o Ponto de Venda (PDV).
 */
@RestController
@RequestMapping("/api/vendas")
@RequiredArgsConstructor
public class VendaController {

    private final VendaService vendaService;

    /**
     * Registra uma nova venda.
     * Acessível por Caixa ou Gerente.
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('ROLE_CAIXA', 'ROLE_GERENTE', 'ROLE_ADMINISTRADOR')")
    public ResponseEntity<Venda> registrarVenda(
            @Valid @RequestBody CreateVendaDTO dto,
            @AuthenticationPrincipal UserDetails userDetails) {

        // userDetails.getUsername() vem do token JWT (validado pelo JwtAuthorizationFilter)
        Venda novaVenda = vendaService.createVenda(dto, userDetails.getUsername());
        return new ResponseEntity<>(novaVenda, HttpStatus.CREATED);
    }

    /**
     * Cancela uma venda.
     * Acessível apenas por Gerente ou Administrador.
     */
    @PutMapping("/{id}/cancelar")
    @PreAuthorize("hasAnyRole('ROLE_GERENTE', 'ROLE_ADMINISTRADOR')")
    public ResponseEntity<Venda> cancelarVenda(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {

        Venda vendaCancelada = vendaService.cancelarVenda(id, userDetails.getUsername());
        return ResponseEntity.ok(vendaCancelada);
    }
}
