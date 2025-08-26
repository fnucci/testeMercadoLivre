package com.testemeli.br.testeMercadoLivre.service;

import com.testemeli.br.testeMercadoLivre.DTOs.entrada.ProdutoIn;
import com.testemeli.br.testeMercadoLivre.DTOs.saida.ProdutoOut;

import java.util.List;

//Contrato de utilização do service, caso no futuro a os casos de uso mudem, será necessario
//alterar apenas a implementacao da classe, pois o contrato sera mantido.
public interface ProdutoService {

    ProdutoOut saveProduto(ProdutoIn produto);

    ProdutoOut findProduto(Integer idProduto);

    List<ProdutoOut> findAllProdutos();

    List<ProdutoOut> compararProdutos(List<Integer> produtos);

    ProdutoOut updateProduto(Integer id, ProdutoIn produto);

    void deletarProduto(Integer id);
}
