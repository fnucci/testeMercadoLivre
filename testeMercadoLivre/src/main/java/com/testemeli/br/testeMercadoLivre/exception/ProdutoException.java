package com.testemeli.br.testeMercadoLivre.exception;

public class ProdutoException extends RuntimeException {

    //Lançada quando há algum problema de leitura ou escrita no arquivo produtos.json
    public ProdutoException(String msg) {
        super(msg);
    }
}
