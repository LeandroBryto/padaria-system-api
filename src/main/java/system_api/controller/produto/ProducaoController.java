package system_api.controller.produto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import system_api.dto.CriarOrdemProducaoDTO;
import system_api.model.produto.OrdemProducao;
import system_api.service.produto.ProducaoService;



@RestController
@RequestMapping("/api/producao")
@PreAuthorize("hasAnyRole('ROLE_PADEIRO', 'ROLE_GERENTE', 'ROLE_ADMINISTRADOR')")
@RequiredArgsConstructor
public class ProducaoController {

    private final ProducaoService producaoService;

    @PostMapping("/ordens")
    public ResponseEntity<OrdemProducao> criarOrdem(
            @Valid @RequestBody CriarOrdemProducaoDTO dto,
            @AuthenticationPrincipal UserDetails userDetails) {

        OrdemProducao ordem = producaoService.criarOrdem(
                dto.receitaId(),
                dto.quantidadeProduzir(),
                dto.dataMeta(),
                userDetails.getUsername()
        );
        return new ResponseEntity<>(ordem, HttpStatus.CREATED);
    }

    @PutMapping("/ordens/{id}/concluir")
    public ResponseEntity<OrdemProducao> concluirOrdem(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {

        OrdemProducao ordem = producaoService.concluirOrdem(id, userDetails.getUsername());
        return ResponseEntity.ok(ordem);
    }
}
