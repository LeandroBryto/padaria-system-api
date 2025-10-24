package system_api.dto;

import system_api.model.produto.Produto;

import java.util.List;

public record AlertaEstoqueDTO(
        List<Produto> produtosEstoqueBaixo,
        List<Produto> produtosValidadeProxima
) {}
