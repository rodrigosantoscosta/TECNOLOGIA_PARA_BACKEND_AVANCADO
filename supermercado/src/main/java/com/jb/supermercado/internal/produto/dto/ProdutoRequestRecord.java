package com.jb.supermercado.internal.produto.dto;

import java.math.BigDecimal;

public record ProdutoRequestRecord(String nome, String codigoBarras, BigDecimal preco, Integer quantidadeEstoque) {
}
