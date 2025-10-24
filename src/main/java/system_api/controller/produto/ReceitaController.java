package system_api.controller.produto;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import system_api.model.produto.Receita;
import system_api.repository.produto.ReceitaRepository;

import java.util.List;

/**
 * Controller (Módulo 3)
 * CRUD de Receitas (Fichas Técnicas).
 */
@RestController
@RequestMapping("/api/receitas")
@PreAuthorize("hasAnyRole('ROLE_GERENTE', 'ROLE_ADMINISTRADOR', 'ROLE_PADEIRO')")
@RequiredArgsConstructor
public class ReceitaController {

    private final ReceitaRepository receitaRepository;

    // TODO: O CRUD de Receitas é complexo (envolve DTOs para Ingredientes).
    // Implementando apenas o GET por enquanto.

    @GetMapping
    public List<Receita> findAll() {
        // ATENÇÃO: Isso irá retornar dados aninhados. Idealmente, usar um DTO.
        return receitaRepository.findAll();
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ROLE_GERENTE', 'ROLE_ADMINISTRADOR')")
    public ResponseEntity<String> createReceita(/*@Valid @RequestBody ReceitaDTO dto*/) {
        // TODO: Implementar lógica de criação com DTO
        return new ResponseEntity<>("Endpoint de criação de receita (TODO)", HttpStatus.CREATED);
    }
}
