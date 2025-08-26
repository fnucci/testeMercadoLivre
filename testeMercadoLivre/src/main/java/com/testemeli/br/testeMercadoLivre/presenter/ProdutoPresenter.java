package com.testemeli.br.testeMercadoLivre.presenter;

import com.testemeli.br.testeMercadoLivre.DTOs.saida.ProdutoOut;
import com.testemeli.br.testeMercadoLivre.domain.Produto;

public class ProdutoPresenter {

    public static ProdutoOut toResponse(Produto produto){
        //Faz a apresentação de dados, dessa forma o contrato de demonstração fica desacoplada das classes com regra de negocio
        //É também um conceito da Clean Arq, que não foi usada nesse projeto
        return new ProdutoOut(produto.getId(), produto.getNomeProduto(), produto.getPrecoProduto(), produto.getEspecificacaoProduto());
    }
}
