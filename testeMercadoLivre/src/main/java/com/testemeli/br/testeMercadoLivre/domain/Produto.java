package com.testemeli.br.testeMercadoLivre.domain;

import com.testemeli.br.testeMercadoLivre.DTOs.entrada.ProdutoIn;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

//Classe dominio da app, evitei usar bibliotecas como Lombok para deixar a classe o mais pura possivel.
public class Produto implements Serializable {

    private static Integer uid = 0;

    Integer id;
    String nomeProduto;
    String urlImagemProduto;
    String descricaoProduto;
    BigDecimal precoProduto;
    Byte avaliacaoProduto;
    String especificacaoProduto;

    public Integer getId() {
        return id;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public String getUrlImagemProduto() {
        return urlImagemProduto;
    }

    public String getDescricaoProduto() {
        return descricaoProduto;
    }

    public BigDecimal getPrecoProduto() {
        return precoProduto;
    }

    public Byte getAvaliacaoProduto() {
        return avaliacaoProduto;
    }

    public String getEspecificacaoProduto() {
        return especificacaoProduto;
    }

    //Construtor default, usado pelo Jackson para Serializar a classe.
    public Produto(){}

    //Construtor usado no update, para manutenção do mesmo ID.
    public Produto(Integer id, String nomeProduto, String urlImagemProduto, String descricaoProduto, BigDecimal precoProduto, Byte avaliacaoProduto, String especificacaoProduto) {
        this.id = id;
        this.nomeProduto = nomeProduto;
        this.urlImagemProduto = urlImagemProduto;
        this.descricaoProduto = descricaoProduto;
        this.precoProduto = precoProduto;
        this.avaliacaoProduto = avaliacaoProduto;
        this.especificacaoProduto = especificacaoProduto;
    }

    //Construtor do create, usado com base no DTO de entrada (Form) chamado ProdutoIn
    public Produto(ProdutoIn produto) {
        uid = uid + 1;
        this.id = uid;
        this.nomeProduto = produto.nomeProduto();
        this.urlImagemProduto = produto.urlImagemProduto();
        this.descricaoProduto = produto.descricaoProduto();
        this.precoProduto = produto.precoProduto();
        this.avaliacaoProduto = produto.avaliacaoProduto();
        this.especificacaoProduto = produto.especificacaoProduto();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Produto produto = (Produto) o;
        return Objects.equals(getId(), produto.getId()) && Objects.equals(getNomeProduto(), produto.getNomeProduto()) && Objects.equals(getUrlImagemProduto(), produto.getUrlImagemProduto()) && Objects.equals(getDescricaoProduto(), produto.getDescricaoProduto()) && Objects.equals(getPrecoProduto(), produto.getPrecoProduto()) && Objects.equals(getAvaliacaoProduto(), produto.getAvaliacaoProduto()) && Objects.equals(getEspecificacaoProduto(), produto.getEspecificacaoProduto());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getNomeProduto(), getUrlImagemProduto(), getDescricaoProduto(), getPrecoProduto(), getAvaliacaoProduto(), getEspecificacaoProduto());
    }

    @Override
    public String toString() {
        return "Produto{" +
                "id=" + id +
                ", nomeProduto='" + nomeProduto + '\'' +
                ", urlImagemProduto='" + urlImagemProduto + '\'' +
                ", descricaoProduto='" + descricaoProduto + '\'' +
                ", precoProduto=" + precoProduto +
                ", avaliacaoProduto=" + avaliacaoProduto +
                ", especificacaoProduto='" + especificacaoProduto + '\'' +
                '}';
    }
}
