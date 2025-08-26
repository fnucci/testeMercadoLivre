package com.testemeli.br.testeMercadoLivre.validation.impl;

import com.testemeli.br.testeMercadoLivre.DTOs.entrada.ProdutoIn;
import com.testemeli.br.testeMercadoLivre.exception.ProdutoInvalidoException;
import com.testemeli.br.testeMercadoLivre.validation.ProdutoValidation;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ProdutoValidationImpl implements ProdutoValidation {

    @Override
    public void validate(ProdutoIn produtoRequest) {

        //Validacao das entradas de dados do DOT (Form) ProdutoIn
        if (produtoRequest.nomeProduto().isEmpty()) {
            throw new ProdutoInvalidoException("O nome do produto e obrigatorio.");
        }
        if (produtoRequest.urlImagemProduto().isEmpty()) {
            throw new ProdutoInvalidoException("A url da imagem do produto e obrigatoria.");
        }
        if (produtoRequest.descricaoProduto().isEmpty()) {
            throw new ProdutoInvalidoException("A descricao do produto e obrigatoria");
        }
        if (produtoRequest.precoProduto() == null || produtoRequest.precoProduto().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ProdutoInvalidoException("O valor do produto deve ser maior que zero.");
        }
        if (produtoRequest.avaliacaoProduto() == null || (produtoRequest.avaliacaoProduto() <= 0 || produtoRequest.avaliacaoProduto() > 5)) {
            throw new ProdutoInvalidoException("A avaliacao do produto deve ser maior que zero e menor ou igual a 5");
        }
        if (produtoRequest.especificacaoProduto().isEmpty()) {
            throw new ProdutoInvalidoException("A especificacao do produto e obrigatoria");
        }
    }
}
