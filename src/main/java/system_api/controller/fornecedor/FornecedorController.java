package system_api.controller.fornecedor;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import system_api.model.fornecedor.Fornecedor;
import system_api.repository.fornecedor.FornecedorRepository;

import java.util.List;

/**
 * Controller (Módulo 3)
 * CRUD de Fornecedores.
 */
@RestController
@RequestMapping("/api/fornecedores")
@PreAuthorize("hasAnyRole('ROLE_GERENTE', 'ROLE_ADMINISTRADOR')")
@RequiredArgsConstructor
public class FornecedorController {

    private final FornecedorRepository fornecedorRepository;

    @PostMapping
    public ResponseEntity<Fornecedor> create(@Valid @RequestBody Fornecedor fornecedor) {
        fornecedor.setId(null);
        return new ResponseEntity<>(fornecedorRepository.save(fornecedor), HttpStatus.CREATED);
    }

    @GetMapping
    public List<Fornecedor> findAll() {
        return fornecedorRepository.findAll();
    }

    // TODO: Implementar restante do CRUD (GET by ID, PUT, DELETE)
}