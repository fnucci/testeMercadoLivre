package com.testemeli.br.testeMercadoLivre.exception;

public class ProdutoNotFountException extends RuntimeException {

    //Lançada quando o produto nao e encontrado
    public ProdutoNotFountException(Integer id) {
        super(String.format("Produto com ID %s nao encontrado", id));
    }
}
