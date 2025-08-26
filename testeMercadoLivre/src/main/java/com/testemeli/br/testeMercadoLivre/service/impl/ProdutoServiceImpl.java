package com.testemeli.br.testeMercadoLivre.service.impl;

import com.testemeli.br.testeMercadoLivre.DTOs.entrada.ProdutoIn;
import com.testemeli.br.testeMercadoLivre.DTOs.saida.ProdutoOut;
import com.testemeli.br.testeMercadoLivre.domain.Produto;
import com.testemeli.br.testeMercadoLivre.exception.ProdutoNotFountException;
import com.testemeli.br.testeMercadoLivre.presenter.ProdutoPresenter;
import com.testemeli.br.testeMercadoLivre.repository.ProdutoRepository;
import com.testemeli.br.testeMercadoLivre.service.ProdutoService;
import com.testemeli.br.testeMercadoLivre.validation.ProdutoValidation;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProdutoServiceImpl implements ProdutoService {

    private ProdutoRepository produtoRepository;
    private List<ProdutoValidation> produtoValidations;

    public ProdutoServiceImpl(ProdutoRepository produtoRepository, List<ProdutoValidation> produtoValidations) {
        this.produtoRepository = produtoRepository;
        this.produtoValidations = produtoValidations;
    }

    @Override
    public ProdutoOut saveProduto(ProdutoIn produtoRequest) {
        //Optei pela validação usando os principios Open Close e Liskov do SOLID
        this.produtoValidations.forEach(v -> v.validate(produtoRequest));
        Produto produtoEntity = new Produto(produtoRequest);
        return ProdutoPresenter.toResponse(produtoRepository.salvar(produtoEntity));
    }

    @Override
    public ProdutoOut findProduto(Integer idProduto) {
        return ProdutoPresenter.toResponse(produtoRepository.buscarPorId(idProduto).orElseThrow(() -> new ProdutoNotFountException(idProduto)));
    }

    @Override
    public List<ProdutoOut> findAllProdutos() {
        return produtoRepository.buscarTodos().stream().map(ProdutoPresenter::toResponse).toList();
    }

    @Override
    public List<ProdutoOut> compararProdutos(List<Integer> produtos) {
        //Tratei a comparação como um Json de objetos distintos, minimo 1 max N
        List<ProdutoOut> compareList = new ArrayList<>();

        for (Integer produtoId : produtos) {
            compareList.add(findProduto(produtoId));
        }
        return compareList;
    }

    @Override
    public ProdutoOut updateProduto(Integer id, ProdutoIn produtoRequest) {
        //Optei pela validação usando os principios Open Close e Liskov do SOLID
        this.produtoValidations.forEach(v -> v.validate(produtoRequest));
        return ProdutoPresenter.toResponse(produtoRepository.atualizar(id, produtoRequest));
    }

    @Override
    public void deletarProduto(Integer id) {
        produtoRepository.deletar(id);
    }
}
