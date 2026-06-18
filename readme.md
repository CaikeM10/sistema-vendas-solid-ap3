# Sistema de Vendas SOLID - AP3

## Sobre o Projeto

O Sistema de Vendas SOLID é uma API REST desenvolvida em Java utilizando Spring Boot, criada como atividade avaliativa da disciplina de Programação Orientada a Objetos Avançada (AP3).

O projeto tem como objetivo gerenciar clientes, produtos, estoque e vendas, aplicando conceitos de Programação Orientada a Objetos (POO), arquitetura em camadas e os princípios SOLID para garantir organização, manutenção e escalabilidade do sistema.

Além da implementação dos módulos de negócio, o projeto contempla documentação da API com Swagger/OpenAPI, persistência de dados utilizando H2 Database e validações de regras de negócio.

---

# Equipe do Projeto

### João Pedro

Responsável pelo módulo de Clientes:

- Entidade Cliente
- ClienteRepository
- IClienteService
- ClienteServiceImpl
- ClienteController
- DTOs de Cliente
- Mapper de Cliente
- Validações de CPF e E-mail

### Bruno Jerônimo

Responsável pelo módulo de Vendas e Regras de Negócio:

- Entidade Venda
- Entidade ItemVenda
- VendaRepository
- IVendaService
- VendaServiceImpl
- VendaController
- Fluxo de vendas
- Validação de estoque
- Cálculo de valor total

### João Victor

Responsável pela Arquitetura e Aplicação dos Princípios SOLID:

- Interfaces de serviços
- Arquitetura baseada em abstrações
- Estratégias de cálculo de venda
- Demonstração dos princípios SOLID
- Organização da estrutura do projeto

### Heitor

Responsável pelos módulos de Produtos e Estoque:

- Entidade Produto
- Entidade Estoque
- ProdutoRepository
- EstoqueRepository
- ProdutoController
- EstoqueController
- DTOs
- Integração principal da aplicação

### Caike Marinho

Responsável pela Integração Final do Projeto:

- Consolidação dos módulos
- Organização do repositório GitHub
- Configuração e validação do projeto
- Swagger/OpenAPI
- Testes finais
- Documentação geral
- Verificação dos endpoints
- Homologação da aplicação

---

# Tecnologias Utilizadas

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- Maven
- H2 Database
- Lombok
- Swagger/OpenAPI
- Jakarta Validation

---

# Arquitetura do Projeto

O projeto segue uma arquitetura em camadas:

```text
controller/
dto/
exception/
model/
repository/
service/
```

### Controller

Responsável por receber requisições HTTP e retornar respostas da API.

### Service

Responsável pelas regras de negócio da aplicação.

### Repository

Responsável pela persistência de dados utilizando Spring Data JPA.

### DTO

Responsável pela transferência de dados entre cliente e servidor.

### Exception

Responsável pelo tratamento global de exceções.

### Model

Representa as entidades persistidas no banco de dados.

---

# Funcionalidades

## Clientes

- Cadastrar cliente
- Listar clientes
- Buscar cliente por ID
- Atualizar cliente
- Excluir cliente

## Produtos

- Cadastrar produto
- Listar produtos
- Buscar produto por ID
- Atualizar produto
- Excluir produto

## Estoque

- Consultar estoque
- Atualizar quantidade em estoque
- Impedir estoque negativo
- Controle automático após vendas

## Vendas

- Registrar vendas
- Consultar vendas
- Consultar vendas por cliente
- Validação de estoque
- Atualização automática do estoque
- Cálculo automático do valor total

---

# Endpoints da API

## Clientes

```http
POST /api/clientes
GET /api/clientes
GET /api/clientes/{id}
PUT /api/clientes/{id}
DELETE /api/clientes/{id}
```

## Produtos

```http
POST /api/produtos
GET /api/produtos
GET /api/produtos/{id}
PUT /api/produtos/{id}
DELETE /api/produtos/{id}
```

## Estoque

```http
GET /api/estoque
GET /api/estoque/{produtoId}
PUT /api/estoque/{produtoId}
```

## Vendas

```http
POST /api/vendas
GET /api/vendas
GET /api/vendas/{id}
GET /api/vendas/cliente/{clienteId}
```

---

# Princípios SOLID Aplicados

## S — Single Responsibility Principle (SRP)

Cada classe possui uma única responsabilidade:

- Controllers → Requisições HTTP
- Services → Regras de negócio
- Repositories → Persistência
- DTOs → Transferência de dados
- Exceptions → Tratamento de erros

---

## O — Open/Closed Principle (OCP)

Através da interface:

```java
CalculadoraVenda
```

Novas estratégias de cálculo podem ser adicionadas sem modificar a lógica existente.

---

## L — Liskov Substitution Principle (LSP)

As implementações concretas respeitam os contratos definidos por suas abstrações, permitindo substituição sem impacto no comportamento da aplicação.

---

## I — Interface Segregation Principle (ISP)

Foram criadas interfaces específicas para cada domínio:

```java
IClienteService
IProdutoService
IEstoqueService
IVendaService
```

---

## D — Dependency Inversion Principle (DIP)

As classes dependem de abstrações ao invés de implementações concretas.

Exemplo:

```java
private final IEstoqueService estoqueService;
private final CalculadoraVenda calculadoraVenda;
```

---

# Regras de Negócio

### Controle de Estoque

- Estoque inicia com quantidade zero.
- Não é permitido estoque negativo.
- Toda venda decrementa automaticamente o estoque.

### Vendas

- Não é permitido vender sem estoque disponível.
- O valor total da venda é calculado automaticamente.
- Todas as vendas ficam registradas no histórico.

### Clientes

- CPF único.
- E-mail único.
- Validações automáticas da API.

---

# Swagger/OpenAPI

Documentação interativa da API:

```text
http://localhost:8080/swagger-ui/index.html
```

Através do Swagger é possível:

- Visualizar endpoints.
- Testar requisições.
- Consultar modelos de entrada e saída.
- Validar respostas da API.

---

# Banco de Dados H2

Console administrativo:

```text
http://localhost:8080/h2-console
```

Configurações:

```text
JDBC URL: jdbc:h2:mem:vendasdb
User: sa
Password:
```

Tabelas geradas automaticamente:

- CLIENTES
- PRODUTOS
- ESTOQUES
- VENDAS
- ITENS_VENDA

---

# Como Executar

## Clonar o projeto

```bash
git clone https://github.com/CaikeM10/sistema-vendas-solid-ap3.git
```

## Acessar a pasta

```bash
cd sistema-vendas-solid-ap3
```

## Compilar

```bash
./mvnw clean install
```

## Executar

```bash
./mvnw spring-boot:run
```

---

# Evidências de Validação

Durante a integração final foram realizados os seguintes testes:

- Build da aplicação com sucesso (BUILD SUCCESS).
- Inicialização completa do Spring Boot.
- Funcionamento do Swagger/OpenAPI.
- Funcionamento do Console H2.
- Criação automática das tabelas.
- Validação dos endpoints REST.
- Testes de cadastro, consulta e vendas.

---

# Considerações Finais

O projeto demonstra a aplicação prática dos conceitos de Programação Orientada a Objetos, arquitetura em camadas e princípios SOLID, utilizando tecnologias modernas do ecossistema Java para construção de APIs REST escaláveis e organizadas.

A versão presente neste repositório corresponde à integração final do trabalho acadêmico AP3, consolidando as contribuições dos integrantes da equipe em uma única aplicação funcional e documentada.
