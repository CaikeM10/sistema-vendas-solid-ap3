# Sistema de Vendas - API RESTful (Spring Boot & SOLID)

Este projeto consiste em uma API RESTful completa para um Sistema de Vendas, desenvolvida como desafio prático para a disciplina de Orientação a Objetos Avançado (4º Semestre de Análise e Desenvolvimento de Sistemas). A aplicação gerencia os módulos de Clientes, Produtos, Controle de Estoque e Registro de Vendas.

O objetivo principal deste projeto é demonstrar a aplicação prática e rigorosa dos cinco princípios **SOLID**, além de padrões de arquitetura limpa com Spring Boot 3.x e Java 17.

---

## 1. Tecnologias Utilizadas

* **Linguagem:** Java 17
* **Framework Principal:** Spring Boot 3.x
* **Acesso a Dados:** Spring Data JPA / Hibernate
* **Banco de Dados:** H2 Database (Banco em memória para testes rápidos)
* **Gerenciador de Dependências:** Maven
* **Produtividade:** Lombok & Java Records (para DTOs)
* **Validação:** Jakarta Bean Validation

---

## 2. Como Executar o Projeto Localmente

### Pré-requisitos
* Ter o **JDK 17** ou superior instalado e configurado nas variáveis de ambiente.
* Ter o **Visual Studio Code** com o pacote *Extension Pack for Java* (da Microsoft) instalado.

### Passo a Passo no VS Code
1.  Abra a pasta raiz do projeto (`vendas`) no VS Code.
2.  Aguarde o VS Code (através do Maven) baixar todas as dependências automáticas. Um indicador de progresso aparecerá na barra inferior.
3.  Certifique-se de que o arquivo `src/main/resources/application.properties` contém as configurações corretas do banco H2:
    ```properties
    spring.datasource.url=jdbc:h2:mem:vendasdb
    spring.datasource.driverClassName=org.h2.Driver
    spring.datasource.username=sa
    spring.datasource.password=
    spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
    spring.jpa.hibernate.ddl-auto=update
    spring.h2.console.enabled=true
    spring.h2.console.path=/h2-console
    ```
4.  Navegue até a classe principal da aplicação em: `src/main/java/com/heitor/vendas/VendasApplication.java`.
5.  Clique no botão **Run** que aparece logo acima da linha do método `public static void main(String[] args)`.
6.  A API iniciará na porta padrão `8080`. Você poderá ver os logs no terminal de execução do VS Code.

### Acesso ao Banco de Dados (Console H2)
Para visualizar as tabelas criadas automaticamente pelo Hibernate em tempo real:
* Acesse no navegador: `http://localhost:8080/h2-console`
* Certifique-se de preencher o campo **JDBC URL** exatamente com: `jdbc:h2:mem:vendasdb`
* Deixe o usuário como `sa` e a senha em branco. Clique em **Connect**.

---

## 3. Lista de Endpoints Disponíveis (Exemplos de Uso)

### 3.1 Módulo de Clientes (`/api/clientes`)
* **POST** `/api/clientes` - Cadastrar um novo cliente.
    ```json
    {
      "nome": "Maria Oliveira",
      "email": "maria.oliveira@email.com",
      "cpf": "123.456.789-00",
      "telefone": "(85) 99999-1234"
    }
    ```
* **GET** `/api/clientes` - Listar todos os clientes.
* **GET** `/api/clientes/{id}` - Buscar um cliente específico pelo ID.
* **PUT** `/api/clientes/{id}` - Atualizar os dados cadastrais de um cliente.
* **DELETE** `/api/clientes/{id}` - Remover um cliente do sistema.

### 3.2 Módulo de Produtos (`/api/produtos`)
* **POST** `/api/produtos` - Cadastrar um novo produto (cria automaticamente o registro de estoque zerado).
    ```json
    {
      "nome": "Notebook Dell Inspiron",
      "descricao": "Intel Core i5, 8GB RAM, 256GB SSD",
      "preco": 3499.90,
      "categoria": "ELETRONICO"
    }
    ```
* **GET** `/api/produtos` - Listar todos os produtos.
* **GET** `/api/produtos/{id}` - Buscar produto por ID.
* **PUT** `/api/produtos/{id}` - Atualizar dados do produto.
* **DELETE** `/api/produtos/{id}` - Remover produto do sistema.

### 3.3 Módulo de Estoque (`/api/estoque`)
* **GET** `/api/estoque` - Listar a situação do estoque de todos os produtos.
* **GET** `/api/estoque/{produtoId}` - Consultar a quantidade em estoque de um produto específico.
* **PUT** `/api/estoque/{produtoId}` - Atualizar manualmente a quantidade em estoque (Não aceita valores negativos).
    ```json
    {
      "quantidade": 50
    }
    ```

### 3.4 Módulo de Vendas (`/api/vendas`)
* **POST** `/api/vendas` - Registrar uma nova venda (Verifica estoque, decrementa e calcula o valor total automaticamente).
    ```json
    {
      "clienteId": 1,
      "itens": [
        {
          "produtoId": 1,
          "quantidade": 2
        }
      ]
    }
    ```
* **GET** `/api/vendas` - Listar o histórico de todas as vendas.
* **GET** `/api/vendas/{id}` - Buscar detalhes de uma venda pelo ID.
* **GET** `/api/vendas/cliente/{clienteId}` - Listar todas as vendas efetuadas por um cliente específico.

---

## 4. Mapeamento dos Princípios SOLID no Código

### **S - Single Responsibility Principle (Princípio da Responsabilidade Única)**
Cada classe possui apenas um único motivo para mudar, dividida estritamente por suas obrigações funcionais:
* **Controllers** (`com.heitor.vendas.controller`): Responsáveis exclusivamente por receber as requisições HTTP, delegar a execução às camadas de negócio e formatar os retornos.
* **Services** (`com.heitor.vendas.service`): Onde reside toda a lógica de negócio estruturada (validações, cálculos de preço e manipulações de estoque).
* **Repositories** (`com.heitor.vendas.repository`): Interfaces dedicadas unicamente à persistência e abstração de consultas ao banco de dados com Spring Data JPA.
* **DTOs / Records** (`com.heitor.vendas.dto`): Classes imutáveis de transporte de dados estruturadas que separam as entidades do banco de dados das entradas/saídas da API.
* **GlobalExceptionHandler** (`com.heitor.vendas.exception`): Centraliza única e exclusivamente o tratamento de erros e respostas da API, mantendo os Controllers limpos de blocos `try-catch`.

### **O - Open/Closed Principle (Princípio do Aberto/Fechado)**
O sistema permite extensões de regras sem a necessidade de modificar classes de negócio consolidadas.
* **Mapeamento:** Foi criada a interface `CalculadoraVenda` no pacote de serviços. A classe `CalculadoraSemDesconto` estipula o comportamento padrão. Caso a empresa decida aplicar novas regras fiscais, taxas ou uma política de cupons de descontos diferenciada (ex: `CalculadoraComDesconto10`), basta criar uma nova classe que implemente a interface e registrá-la como `@Component`, eliminando qualquer alteração ou quebra no fluxo interno de `VendaServiceImpl`.

### **L - Liskov Substitution Principle (Princípio da Substituição de Liskov)**
As classes derivadas ou implementações concretas podem substituir perfeitamente suas abstrações base sem quebrar a consistência da aplicação.
* **Mapeamento:** Qualquer implementação da interface `CalculadoraVenda` pode ser injetada dinamicamente dentro de `VendaServiceImpl` sem alterar a corretude do fluxo de fechamento de carrinho. O mesmo princípio se aplica às entidades de domínio que interagem nativamente com os repositórios JPA genéricos.

### **I - Interface Segregation Principle (Princípio da Segregação de Interfaces)**
Classes clientes não devem ser forçadas a depender de métodos que não utilizam, evitando interfaces volumosas ou genéricas demais.
* **Mapeamento:** As capacidades funcionais foram granularmente segregadas em interfaces coesas específicas do domínio: `IClienteService`, `IProdutoService`, `IEstoqueService` e `IVendaService`. Desse modo, o módulo de estoque expõe apenas recursos pertinentes a seu contexto, sem inchar o contrato de produtos ou vendas.

### **D - Dependency Inversion Principle (Princípio da Inversão de Dependência)**
Módulos de alto nível não dependem diretamente de módulos de baixo nível; ambos dependem diretamente de abstrações claras.
* **Mapeamento:** Os Controllers (Alto Nível) não conhecem as classes de implementação do serviço (`ServiceImpl`), eles dependem unicamente das interfaces (Abstrações) como `IProdutoService`. Da mesma forma, as implementações de serviço dependem diretamente de abstrações do Spring Data JPA (`ProdutoRepository`). A injeção automatizada é orquestrada de forma limpa pelo container do Spring Framework através da anotação `@RequiredArgsConstructor` do Lombok atuando diretamente sobre atributos declarados como `private final`.

---

## 5. Decisões de Design e Justificativas Arquiteturais

1.  **Utilização de Java Records para DTOs:** Introduzidos de forma definitiva no Java 14+, os *Records* eliminam completamente o código repetitivo (*boilerplate*) para classes de transporte de dados. Eles fornecem imutabilidade nativa por padrão, encapsulamento automático e clareza posicional de atributos de forma superior a classes tradicionais com Lombok.
2.  **Isolamento do Módulo de Estoque:** O estoque não foi acoplado como um simples atributo numérico dentro da entidade `Produto`. Ele foi elevado a uma entidade e tabela independente (`Estoque`) com relacionamento `@OneToOne`. Essa decisão de design isola as mudanças de estado físico do produto (nome, categoria) do controle de movimentações logísticas, facilitando auditorias futuras de entradas/saídas de mercadoria.
3.  **Tratamento Centralizado de Exceções de Domínio:** A criação de exceções customizadas do sistema como `EstoqueInsuficienteException` estipula uma arquitetura de falha limpa baseada no protocolo HTTP. Mapeado no `GlobalExceptionHandler`, o sistema responde nativamente com o código de status HTTP `422 (Unprocessable Entity)` para quebras de regras de negócio, e `404 (Not Found)` para recursos inválidos, fornecendo respostas estruturadas e previsíveis aos clientes integradores

# Roteiro de Testes - Sistema de Vendas

Este documento contém exclusivamente os endpoints, cargas de dados (JSON) e comandos SQL necessários para validar o funcionamento da API e a integridade do banco de dados.

---

## 1. Testes da API REST (Thunder Client / Postman)

Siga a ordem abaixo para simular uma operação completa no sistema.

### 1.1 Cadastrar Cliente
* **Método:** `POST`
* **URL:** `http://localhost:8080/api/clientes`
* **Body (JSON):**
```json
{
  "nome": "Heitor Desenvolvedor",
  "email": "heitor@email.com",
  "cpf": "123.456.789-09",
  "telefone": "(85) 99999-1234"
}
```

### 1.2 Cadastrar Produto
* **Método:** `POST`
* **URL:** `http://localhost:8080/api/produtos`
* **Body (JSON):**
```json
{
  "nome": "Notebook Dell Inspiron",
  "descricao": "Intel Core i5, 8GB RAM, 256GB SSD",
  "preco": 3499.90,
  "categoria": "ELETRONICO"
}
```

### 1.3 Abastecer Estoque
* **Método:** `PUT`
* **URL:** `http://localhost:8080/api/estoque/1`
* **Body (JSON):**
```json
{
  "quantidade": 50
}
```

### 1.4 Realizar Venda (Caminho Feliz)
* **Método:** `POST`
* **URL:** `http://localhost:8080/api/vendas`
* **Body (JSON):**
```json
{
  "clienteId": 1,
  "itens": [
    {
      "produtoId": 1,
      "quantidade": 2
    }
  ]
}
```

### 1.5 Testar Validação de Negócio (Estoque Insuficiente)
* **Método:** `POST`
* **URL:** `http://localhost:8080/api/vendas`
* **Body (JSON):**
```json
{
  "clienteId": 1,
  "itens": [
    {
      "produtoId": 1,
      "quantidade": 100
    }
  ]
}
```

---

## 2. Testes do Banco de Dados (Console H2)

Utilize os dados e comandos abaixo para verificar como as tabelas foram afetadas após os testes da API.

### Dados de Acesso
* **Link:** `http://localhost:8080/h2-console`
* **JDBC URL:** `jdbc:h2:mem:vendasdb`
* **Username:** `sa`
* **Password:** *(deixe o campo em branco)*

### Comandos SQL de Validação
Copie e execute as consultas abaixo para auditar as tabelas:

```sql
-- Verificar se o cliente foi salvo
SELECT * FROM clientes;

-- Verificar o produto cadastrado
SELECT * FROM produtos;

-- Verificar se a quantidade do estoque baixou de 50 para 48 após a venda
SELECT * FROM estoques;

-- Consultar a venda gerada e o valor total calculado automaticamente
SELECT * FROM vendas;

-- Consultar o detalhamento dos produtos que compõem a venda
SELECT * FROM itens_venda;
```