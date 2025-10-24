package system_api.service.produto;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import system_api.dto.ProdutoDTO;
import system_api.exception.ResourceNotFoundException;
import system_api.model.produto.Produto;
import system_api.repository.produto.ProdutoRepository;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Serviço (Módulo 3)
 * CRUD básico para Produtos.
 */
@Service
@RequiredArgsConstructor
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoDTO create(ProdutoDTO dto) {
        Produto p = dto.toEntity();
        p.setId(null); // Garante que é uma criação
        return ProdutoDTO.fromEntity(produtoRepository.save(p));
    }

    public ProdutoDTO update(Long id, ProdutoDTO dto) {
        Produto p = produtoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto", "id", id));

        // Atualiza os campos (exceto ID)
        p.setNome(dto.nome());
        p.setCodigoBarras(dto.codigoBarras());
        p.setPrecoVenda(dto.precoVenda());
        p.setPrecoCusto(dto.precoCusto());
        p.setUnidadeMedida(dto.unidadeMedida());
        p.setEstoqueAtual(dto.estoqueAtual());
        p.setEstoqueMinimo(dto.estoqueMinimo());
        p.setDataValidade(dto.dataValidade());

        return ProdutoDTO.fromEntity(produtoRepository.save(p));
    }

    public ProdutoDTO findById(Long id) {
        return produtoRepository.findById(id)
                .map(ProdutoDTO::fromEntity)
                .orElseThrow(() -> new ResourceNotFoundException("Produto", "id", id));
    }

    public List<ProdutoDTO> findAll() {
        return produtoRepository.findAll().stream()
                .map(ProdutoDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public void delete(Long id) {
        if (!produtoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Produto", "id", id);
        }
        // TODO: Adicionar lógica para verificar se o produto está em uso
        // (em Vendas, Receitas) antes de deletar.
        produtoRepository.deleteById(id);
    }
}
