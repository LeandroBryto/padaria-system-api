package system_api.controller.produto;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import system_api.dto.AlertaEstoqueDTO;
import system_api.dto.EntradaEstoqueDTO;
import system_api.model.produto.Produto;
import system_api.service.produto.EstoqueService;

/**
 * Controller (Módulo 3)
 * Endpoints para gerenciamento direto de estoque (entradas, perdas, alertas).
 */
@RestController
@RequestMapping("/api/estoque")
@PreAuthorize("hasAnyRole('ROLE_GERENTE', 'ROLE_ADMINISTRADOR')")
@RequiredArgsConstructor
public class EstoqueController {

    private final EstoqueService estoqueService;

    /**
     * Registra uma entrada manual de mercadoria (ex: compra de fornecedor).
     */
    @PostMapping("/entrada-manual")
    public ResponseEntity<Produto> registrarEntradaManual(
            @Valid @RequestBody EntradaEstoqueDTO dto,
            @AuthenticationPrincipal UserDetails userDetails) {

        Produto p = estoqueService.darEntrada(dto.produtoId(), dto.quantidade(), userDetails.getUsername());
        return ResponseEntity.ok(p);
    }

    /**
     * Registra uma perda de produto (desperdício, vencimento).
     */
    @PostMapping("/perda")
    public ResponseEntity<Produto> registrarPerda(
            @Valid @RequestBody EntradaEstoqueDTO dto,
            @AuthenticationPrincipal UserDetails userDetails) {

        Produto p = estoqueService.registrarPerda(dto.produtoId(), dto.quantidade(), userDetails.getUsername());
        return ResponseEntity.ok(p);
    }

    /**
     * Retorna produtos com estoque baixo ou validade próxima.
     */
    @GetMapping("/alertas")
    public ResponseEntity<AlertaEstoqueDTO> getAlertasEstoque() {
        return ResponseEntity.ok(estoqueService.getAlertasEstoque());
    }
}