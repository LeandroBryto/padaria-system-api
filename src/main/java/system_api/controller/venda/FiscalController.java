package system_api.controller.venda;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import system_api.service.venda.FiscalService;

@RestController
@RequestMapping("/api/fiscal")
@PreAuthorize("hasAnyRole('ROLE_GERENTE', 'ROLE_ADMINISTRADOR')")
@RequiredArgsConstructor
@Deprecated // TODO: Implementar futuramente
public class FiscalController {

    private final FiscalService fiscalService;

    @PostMapping("/nfc-e")
    public ResponseEntity<String> emitirNFCe(/*@RequestBody VendaIdDTO dto*/) {
        // Long vendaId = dto.vendaId();
        Long vendaIdSimulada = 1L;
        String xml = fiscalService.simularEmissaoNFCe(vendaIdSimulada);
        return ResponseEntity.ok("NFC-e (simulada) emitida: " + xml);
    }

    @GetMapping("/xmls")
    public ResponseEntity<String[]> getXMLs() {
        return ResponseEntity.ok(fiscalService.listarXMLs());
    }
}