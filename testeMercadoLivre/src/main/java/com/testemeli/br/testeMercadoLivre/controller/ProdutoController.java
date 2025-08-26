package com.testemeli.br.testeMercadoLivre.controller;

import com.testemeli.br.testeMercadoLivre.DTOs.entrada.ProdutoIn;
import com.testemeli.br.testeMercadoLivre.DTOs.saida.ProdutoOut;
import com.testemeli.br.testeMercadoLivre.service.ProdutoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping
    public List<ProdutoOut> findAllProdutos() {
        return produtoService.findAllProdutos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoOut> findProduto(@PathVariable Integer id) {
        return ResponseEntity.ok(produtoService.findProduto(id));
    }

    @PostMapping
    public ResponseEntity<ProdutoOut> cadastrarProduto(@RequestBody ProdutoIn produto, UriComponentsBuilder uriBuilder) {
        ProdutoOut produtoOut = produtoService.saveProduto(produto);
        //Depois de criado, chama a URL do "GET" para exibir os dados do produto
        URI uri = uriBuilder.path("/produtos/{id}").buildAndExpand(produtoOut.id()).toUri();
        return ResponseEntity.created(uri).body(produtoOut);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoOut> updateProdutos(@PathVariable Integer id, @RequestBody ProdutoIn produto) {
        return ResponseEntity.ok(produtoService.updateProduto(id, produto));
    }

    @GetMapping("/comparar")
    public List<ProdutoOut> comparar(@RequestBody List<Integer> idProdutos) {
        return produtoService.compararProdutos(idProdutos);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        produtoService.deletarProduto(id);
        return ResponseEntity.noContent().build();
    }
}
