# Mercado livre test

------------Arquitetura-------------

A arquitetura dessa demo seguiu o padrão de micro-serviços REST, dada a baixa
complexidade exigida na proposta do projeto, que não justificava o uso da
Clean Architecture. Utilizei o padrão Model-View-Controller (MVC) separando as
camadas de dominio, visualização e regras de negócio da aplicação, além
disso, apliquei os 5 principios do SOLID para proporcionar um código mais 
independente, com responsabilidades bem definicas, fácil de expandir e de manter.
Implementei também mensagens de erro customizadas, bem mais amigáveis que um
stacktrace da JVM. Não adicionei Logs, Docker e nem testes unitários.

De tecnologias, usamos algumas, são elas:

Java 17
Spring Framework (boot, web, jpa).
Maven
Github (publiquei em meu git publico para portfolio).
IntelliJ Idea

Porque Java?

Optei em fazer o projeto em Java 17 apesar de terem versões mais novas, somente porque
não vi necessidade atualizar meu ambiente para usufruir dos recursos mais novos proporcionados
pela JVM, além disso, o java ainda é uma das linguagens de programação mais aceitas no mercado
o que torna a busca por profissionais menos custosa, além de possuir uma comunidade Open Source
engajada a solucionar os problemas que são reportados.

Explicando o projeto.

Tomei uma abordagem simples de como desenvolver esse desafio de comparação de produtos.

O projeto consiste em um CRUD (Create Read Update Delete) com funções bem descritas,
dessa forma é possível criar, buscar, atualizar e remover produtos antes de compara-los.
Há dois arquivos cruciais para o correto funcionamento da API, o arquivo produtos.json e
o arquivo "MercadoLivre Test.postman_collection.json".

O arquivo produtos.json, simula nosso banco de dados, ele é o arquivo onde todos os produtos
são persistidos, tudo criado, removido ou atualizado pelos endpoints da API culmina na escrita
desse arquivo, e, toda vez que a aplicação "sobe", esse arquivo é regerado, o que "simula" um
banco de dados em memória.

O arquivo "MercadoLivre Test.postman_collection.json" é uma coleção do postman contendo
as requisições HTTP funcionais da API, são um total de 6:

GET - Buscar Produto
GET - Buscar Todos
GET - Comparar
POST - Criar Produto
PUT - Atualizar Produto
DELETE - Remover Produto

Os nomes são auto-explicativos, com excessão do comparar, em que o o corpo da requisição
necessita de uma lista de idProdutos, esses ids serão buscados no arquivo de persistência
produtos.json e então serão devolvidos em forma de lista para que seja a feita a comparação.

Sobre a IA, utilizei o Gemini 2.5 flash para me ajudar com a persistencia dos objetos java
em um arquivo JSON armazenado na própria aplicação, com a resposta, tirei insights e desenvolvi
minha própria lógica com as configurações que achei relevante do ObjectMapper, poderia te-la
utilizado também ,a geração de testes unitários, porém não o fiz.

Setup:
Será necessário o utilitário maven baixado e configurado na variável path do seu computador.
Baixe este projeto.
Abra o cmd (prompt de comando), navegue até o diretório deste projeto no computador
e digite o comando: "mvn -U clean install" para que o maven limpe o cache, baixe as dependencias.
Depois, abra o projeto em sua IDE favorita, aqui, utilizei o Idea, navegue até encontrar a classe
TesteMercadoLivreApplication.java, abra essa classe e execute ela clicando no "RUN" da sua IDE.
Após a aplicação subir (em média 4 segundos) voce já poderá utilizar a coleção do postman
que forneci para efetuar as chamadas HTTP e ver a api em funcionamento.

Cenario recomendado:

- Crie ao menos 2 produtos usando a requisição POST.
- Atualize dados desses produtos usando a requisição PUT.
- Busque os produtos usando as requisições GET "Find Produto" ou "Find all".
- Visualize os objetos retornados pela requisição GET "Compare", colocando na lista os IDs dos produtos que deseja comparar.
- Delete os produtos utilizando a requisição DELETE.

Importante:
Todos os campos contidos no POST e no PUT são obrigatórios, caso deseje visualizar as mensagens
customizadas, insira campos vazios ou nulos no corpo das requisições.

Caso voce informe nos endpoints GET, PUT ou DELETE um id que não pertença a nenhum produto,
a API tamvém retornara uma mensagems customizada.

Caso ocorram erros de IO por algum motivo, uma mensagem customizada também será retornada.