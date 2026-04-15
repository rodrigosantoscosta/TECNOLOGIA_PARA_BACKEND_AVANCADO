package com.jb.supermercado.produto.dto;

import java.math.BigDecimal;

public record ProdutoResponseRecord(Long id, String nome, String codigoBarras, BigDecimal preco, Integer quantidadeEstoque) {
}
