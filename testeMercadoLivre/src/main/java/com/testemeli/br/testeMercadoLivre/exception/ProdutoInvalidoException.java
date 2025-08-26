package com.testemeli.br.testeMercadoLivre.exception;

public class ProdutoInvalidoException extends RuntimeException{

    //Lançada quando há algum erro na validação do ProdutoIn
    public ProdutoInvalidoException (String msg){
        super(msg);
    }
}
