package com.testemeli.br.testeMercadoLivre.repository.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.testemeli.br.testeMercadoLivre.DTOs.entrada.ProdutoIn;
import com.testemeli.br.testeMercadoLivre.domain.Produto;
import com.testemeli.br.testeMercadoLivre.exception.ProdutoException;
import com.testemeli.br.testeMercadoLivre.exception.ProdutoNotFountException;
import com.testemeli.br.testeMercadoLivre.repository.ProdutoRepository;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ProdutoRepositoryImpl implements ProdutoRepository {

    private static final String FILE_PATH = "produtos.json";
    private final ObjectMapper objectMapper = new ObjectMapper();

    //Construtor da classe, aqui sao feitas as confs de persistencia em arquivo
    public ProdutoRepositoryImpl() throws IOException {
        // Fecha o arquivo para garantir que nao ocorra concorrencia
        objectMapper.configure(JsonParser.Feature.AUTO_CLOSE_SOURCE, true);
        //Evita erros de escrita com dados do tipo BigDecimal
        objectMapper.configure(JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN, true);
        File file = new File(FILE_PATH);
        //Sempre cria um novo arquivo produtos.json quando a app roda
        objectMapper.writeValue(file, new ArrayList<>());
    }

    private List<Produto> lerArquivo() throws IOException {
        //Le o arquivo e recupera os dados serializados
        return objectMapper.readValue(new File(FILE_PATH), new TypeReference<>() {
        });
    }

    private void escreverArquivo(List<Produto> produtos) throws IOException {
        //Escreve a entidade Produto no arquivo de persistencia
        objectMapper.writeValue(new File(FILE_PATH), produtos);
    }

    @Override
    public Produto salvar(Produto produto) {
        try {
            List<Produto> produtos = lerArquivo();
            produtos.add(produto);
            //Salva o produto no arquivo
            escreverArquivo(produtos);
            return produto;
        } catch (IOException e) {
            // Lançar uma exceção específica de persistência
            throw new ProdutoException("Erro ao salvar o produto");
        }

    }

    @Override
    public Optional<Produto> buscarPorId(Integer id) {
        try {
            List<Produto> produtos = lerArquivo();
            //Procura o produto no arquivo de persistencia pelo seu id correspondente
            return produtos.stream()
                    .filter(p -> p.getId().equals(id))
                    .findFirst();
        } catch (IOException e) {
            throw new ProdutoNotFountException(id);
        }
    }

    @Override
    public List<Produto> buscarTodos() {
        try {
            //Le e retorna toda a lista de produtos persistidos
            return lerArquivo();
        } catch (IOException e) {
            throw new ProdutoException("Erro ao buscar todos os produtos");
        }
    }

    @Override
    public void deletar(Integer id) {
        try {
            List<Produto> produtos = lerArquivo();
            Optional<Produto> produtoExistente = buscarPorId(id);
            //Verifica se existe um produto com o id informado
            if (produtoExistente.isPresent()) {
                //Retira o produto da lista
                produtos.removeIf(p -> p.getId().equals(id));
                //Grava a lista nova
                escreverArquivo(produtos);
            } else {
                throw new ProdutoNotFountException(id);
            }
        } catch (IOException e) {
            throw new ProdutoException("Erro ao deletar o produto");
        }
    }

    @Override
    public Produto atualizar(Integer id, ProdutoIn produto) {
        try {
            List<Produto> produtos = lerArquivo();
            Optional<Produto> produtoExistente = buscarPorId(id);
            //Verifica se existe um produto com o id informado
            if (produtoExistente.isPresent()) {
                //Obtem o indice na lista de produtos
                int index = produtos.indexOf(produtoExistente.get());
                //Utiliza o construtor com todos os argumentos para preencher os dados atualizado do produto + o id
                Produto updated = new Produto(produtoExistente.get().getId()
                        , produto.nomeProduto()
                        , produto.urlImagemProduto()
                        , produto.descricaoProduto()
                        , produto.precoProduto()
                        , produto.avaliacaoProduto()
                        , produto.especificacaoProduto());
                //Altera o produto no indice informado
                produtos.set(index, updated);
                //Persiste a nova lista
                escreverArquivo(produtos);
                return updated;
            } else {
                // Lidar com o caso de não encontrar o produto
                throw new ProdutoNotFountException(id);
            }
        } catch (IOException e) {
            throw new ProdutoException("Erro ao atualizar o produto");
        }
    }
}

