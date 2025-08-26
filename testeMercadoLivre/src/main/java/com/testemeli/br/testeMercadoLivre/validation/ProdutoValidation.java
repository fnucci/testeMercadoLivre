package com.testemeli.br.testeMercadoLivre.validation;

import com.testemeli.br.testeMercadoLivre.DTOs.entrada.ProdutoIn;

//Contrato de utilização das validações de entrada dos dados.
//qualquer classe que implemente a validação passara a ser executada.
public interface ProdutoValidation {

    void validate(ProdutoIn produtoRequest);
}
