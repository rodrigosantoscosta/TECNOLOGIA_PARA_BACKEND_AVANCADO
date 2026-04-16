
Atividade Prática: Sistema de Gestão de Supermercado (Backend)

## Contexto do Projeto
Estamos desenvolvendo uma API para um **Supermercado**. O módulo de Cadastro de Usuários já foi iniciado. Agora, precisamos finalizar as funcionalidades de usuários e implementar o coração do sistema: o **Cadastro de Produtos**.

## Objetivo
Consolidar os conhecimentos de **Arquitetura em Camadas** (Controller, Service, Repository) e o padrão **DTO (Data Transfer Object)** com mapeamento manual, garantindo que a aplicação seja segura e escalável.

---

## Parte 1: Finalizando o Módulo de Usuários
No seu projeto base, o `UsuarioController` e o `UsuarioService` já possuem a listagem e o cadastro. Complete o ciclo de vida da entidade implementando:

1.  **Atualização de Cadastro (PUT):** O endpoint deve receber o `id` na URL e um `UsuarioRequest` no corpo. Deve-se atualizar o nome, e-mail e senha do usuário.
2.  **Remoção de Usuário (DELETE):** O endpoint deve receber o `id` e apagar o registro do banco de dados. Caso o ID não exista, deve-se lançar uma exceção de "Usuário não encontrado".

> **Status HTTP** de sucesso esperado para a remoção: `204 No Content`.

---

##  Parte 2: Novo Módulo de Produtos
Você deve criar do zero o CRUD completo para a entidade **Produto**, seguindo rigorosamente a arquitetura do projeto.

### **Especificações da Entidade (ProdutoEntity):**
* **Tabela no Banco (H2):** `TB_PRODUTO`
* **Atributos:**
    * `id` (Long, Autoincremento)
    * `nome` (String, Ex: "Arroz 5kg")
    * `codigoBarras` (String, Único)
    * `preco` (Double ou BigDecimal)
    * `quantidadeEstoque` (Integer)

### **Requisitos de Implementação:**

* **DTOs:** Use **Records** para criar o `ProdutoRequest` (entrada) e `ProdutoResponse` (saída - deve retornar todos os campos menos dados sensíveis de sistema).
* **Mapper:** Crie a classe `ProdutoMapper` para converter manualmente entre Entidade e DTO.
* **Camadas:** Implementar `ProdutoRepository`, `ProdutoService` (com lógica de negócio) e `ProdutoController` (com os endpoints `/v1/produtos`).

---

### **Critérios de Avaliação**
* [ ] Separação correta de responsabilidades entre as camadas.
* [ ] Uso adequado dos métodos HTTP (GET, POST, PUT, DELETE).
* [ ] Implementação correta dos Mappers sem expor a Entidade no Controller.

---
Exercicio pratico 16/04/2026

Com base no que já foi desenvolvido para a entidade , implemente agora o módulo de seguindo o mesmo padrão arquitetural do projeto.

https://github.com/JonasBernardino/supermercado

Objetivo

Criar a funcionalidade completa de , aplicando os conceitos vistos em aula sobre:
entidade JPA;
DTO de entrada e saída;
mapper;
repository;
service;
validação com @Valid;
tratamento de exceções;
organização em camadas.


Requisitos do exercício

Você deverá criar a estrutura completa para , contendo no mínimo:
1. Entidade

Criar a entidade ProdutoEntity com os seguintes atributos:
id
nome
descricao
preco
quantidadeEstoque
status

2. DTOs

Criar:
ProdutoRequestRecord
ProdutoResponseRecord
O DTO de entrada deve utilizar validações com Bean Validation, como por exemplo:
nome obrigatório;
descrição obrigatória;
preço maior que zero;
quantidade em estoque não negativa;
status obrigatório.

3. Mapper

Criar a classe ProdutoMapperRecord para:
converter ProdutoRequestRecord em ProdutoEntity;
converter ProdutoEntity em ProdutoResponseRecord;
converter lista de entidades em lista de response.

4. Repository

Criar o ProdutoRepository utilizando Spring Data JPA.

Também adicione pelo menos uma verificação de negócio, por exemplo:
verificar se já existe produto com o mesmo nome.

5. Service

Criar o ProdutoService com os métodos:
cadastrar produto;
listar produtos;
buscar produto por id;
atualizar produto;
remover produto.

6. Exceptions

Implementar o tratamento de exceções seguindo o padrão já existente no projeto.

Você deve utilizar:
exceção para recurso não encontrado;
exceção de regra de negócio, se necessário;
tratamento global no GlobalExceptionHandler.


7. Validação

Utilizar @Valid no controller para validar os dados recebidos no cadastro e atualização.

Regras mínimas esperadas
Não permitir cadastro de produto com dados inválidos;
Não permitir busca ou atualização de produto inexistente sem tratamento adequado;
Não permitir cadastro de produto com nome duplicado, caso essa regra seja implementada.