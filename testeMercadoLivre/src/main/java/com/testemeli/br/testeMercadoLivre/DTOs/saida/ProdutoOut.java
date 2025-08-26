package com.testemeli.br.testeMercadoLivre.DTOs.saida;

import java.math.BigDecimal;

//DTO de saída
public record ProdutoOut(
        Integer id,
        String nomeProduto,
        BigDecimal precoProduto,
        String especificacaoProduto
) {
}
