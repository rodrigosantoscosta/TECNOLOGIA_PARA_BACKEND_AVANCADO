package com.jb.supermercado.exception.response;

public record ErroPadraoResponse(
        int status,
        String erro,
        String mensagem
) {
}
