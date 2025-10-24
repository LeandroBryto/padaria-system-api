package system_api.controller.conta;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import system_api.dto.FluxoCaixaDTO;
import system_api.enums.conta.ContaStatus;
import system_api.model.conta.ContaPagar;
import system_api.repository.conta.ContaPagarRepository;
import system_api.service.conta.FinanceiroService;

import java.time.LocalDate;
import java.util.List;

/**
 * Controller (Módulo 4)
 * Endpoints para o Financeiro.
 * Acessível apenas por Administrador.
 */
@RestController
@RequestMapping("/api/financeiro")
@PreAuthorize("hasRole('ROLE_ADMINISTRADOR')")
@RequiredArgsConstructor
public class FinanceiroController {

    private final FinanceiroService financeiroService;
    private final ContaPagarRepository contaPagarRepository;

    @GetMapping("/fluxo-caixa")
    public ResponseEntity<FluxoCaixaDTO> getFluxoCaixa(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fim) {

        return ResponseEntity.ok(financeiroService.getFluxoCaixa(inicio, fim));
    }

    // --- CRUD Contas a Pagar ---

    @PostMapping("/contas-pagar")
    public ResponseEntity<ContaPagar> createContaPagar(@Valid @RequestBody ContaPagar conta) {
        conta.setId(null);
        conta.setStatus(ContaStatus.PENDENTE); // Garante que começa pendente
        return new ResponseEntity<>(contaPagarRepository.save(conta), HttpStatus.CREATED);
    }

    @GetMapping("/contas-pagar")
    public List<ContaPagar> getContasPagar() {
        return contaPagarRepository.findAll();
    }

    // TODO: Implementar PUT (para pagar conta) e DELETE
}