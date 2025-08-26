package com.testemeli.br.testeMercadoLivre.repository;

import com.testemeli.br.testeMercadoLivre.DTOs.entrada.ProdutoIn;
import com.testemeli.br.testeMercadoLivre.domain.Produto;

import java.util.List;
import java.util.Optional;

//Contrato de utilização do repository, caso no futuro a persistencia mude, será necessario
//alterar apenas a implementacao da classe, pois o contrato sera mantido.
public interface ProdutoRepository {

    Produto salvar(Produto produto);

    Optional<Produto> buscarPorId(Integer id);

    List<Produto> buscarTodos();

    void deletar(Integer id);

    Produto atualizar(Integer id, ProdutoIn produto);
}
