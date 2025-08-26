package com.testemeli.br.testeMercadoLivre.DTOs.entrada;

import java.math.BigDecimal;

//DTO de entrada (Form)
public record ProdutoIn(
        String nomeProduto,
        String urlImagemProduto,
        String descricaoProduto,
        BigDecimal precoProduto,
        Byte avaliacaoProduto,
        String especificacaoProduto
) {
}
