# Finance Control API

API REST para gerenciamento financeiro pessoal desenvolvida com Java e Spring Boot.

## Tecnologias

* Java 21
* Spring Boot
* Spring Data JPA
* Spring Security
* PostgreSQL
* OpenAPI / Swagger
* Maven

## Funcionalidades

* Cadastro de receitas
* Cadastro de categorias
* Listagem de receitas
* Listagem de categorias
* Busca por ID
* Tratamento global de exceções
* Documentação automática com Swagger

## Estrutura do Projeto

* Controller
* Service
* Repository
* DTO
* Entity
* Exception Handler

## Como executar

### Clonar projeto

git clone https://github.com/SEU-USUARIO/finance-control.git

### Configurar banco PostgreSQL

Criar banco:

finance_control

### Executar aplicação

mvn spring-boot:run

## Swagger

Acesse:

http://localhost:8080/swagger-ui/index.html

## Variáveis de Ambiente

Configure as seguintes variáveis:

DB_URL=jdbc:postgresql://localhost:5432/finance_control

DB_USER=postgres

DB_PASSWORD=sua_senha

## Autor

Wallace
