package system_api.controller.turno;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import system_api.dto.AbrirCaixaDTO;
import system_api.dto.FechamentoCaixaDTO;
import system_api.model.turno.TurnoCaixa;
import system_api.service.turno.CaixaService;

/**
 * Controller (Módulo 2)
 * Endpoints para gerenciamento de Turno/Caixa.
 */
@RestController
@RequestMapping("/api/caixa")
@PreAuthorize("hasAnyRole('ROLE_CAIXA', 'ROLE_GERENTE', 'ROLE_ADMINISTRADOR')")
@RequiredArgsConstructor
public class CaixaController {

    private final CaixaService caixaService;

    @PostMapping("/abrir")
    public ResponseEntity<TurnoCaixa> abrirCaixa(
            @Valid @RequestBody AbrirCaixaDTO dto,
            @AuthenticationPrincipal UserDetails userDetails) {

        TurnoCaixa turno = caixaService.abrirTurno(dto, userDetails.getUsername());
        return new ResponseEntity<>(turno, HttpStatus.CREATED);
    }

    @PostMapping("/fechar")
    public ResponseEntity<FechamentoCaixaDTO> fecharCaixa(
            @AuthenticationPrincipal UserDetails userDetails) {

        FechamentoCaixaDTO resumo = caixaService.fecharTurno(userDetails.getUsername());
        return ResponseEntity.ok(resumo);
    }
}

