# GTA VI API

API RESTful desenvolvida em Java com Spring Boot para o gerenciamento de entidades inspiradas no universo de GTA VI, incluindo personagens, armas, veículos e missões.

## Funcionalidades Implementadas

- **CRUD Completo:** Operações de criação, leitura (geral e por ID), atualização e exclusão para quatro recursos principais:
  - Personagens (`/api/personagens`)
  - Armas (`/api/armas`)
  - Veículos (`/api/veiculos`)
  - Missões (`/api/missoes`)
- **Validação de Dados:** Implementação do Bean Validation (`spring-boot-starter-validation`) nas entidades para garantir a integridade dos dados recebidos nas requisições (uso de anotações como `@NotBlank`, `@NotNull`, `@Size` e `@URL`), bloqueando registros vazios, fora do limite de caracteres ou com links inválidos antes da persistência no banco.
- **Documentação Interativa:** Configuração do Swagger UI via Springdoc OpenAPI com informações personalizadas da API e agrupamento de endpoints por tags nos controllers.
- **Persistência em Banco de Dados:** Mapeamento objeto-relacional com Spring Data JPA e integração com MySQL.

## Tecnologias e Dependências

- **Linguagem:** Java 25
- **Framework:** Spring Boot
- **Gerenciador de Dependências:** Maven (`pom.xml`)
- **Principais Dependências Configuradas:**
  - `spring-boot-starter-web`: Construção dos endpoints REST.
  - `spring-boot-starter-data-jpa`: Camada de abstração e persistência de dados.
  - `mysql-connector-j`: Driver de conexão com o banco de dados MySQL.
  - `spring-boot-starter-validation`: Validação declarativa dos atributos das entidades.
  - `springdoc-openapi-starter-webmvc-ui`: Geração automática da documentação OpenAPI 3 e interface Swagger UI.

## Estrutura do Projeto

```text
src/main/java/com/dt2/gtavi/
├── config/
│   └── OpenApiConfig.java          # Configurações de metadados do Swagger/OpenAPI
├── controller/
│   ├── ArmaController.java         # Endpoints de armas com @Tag
│   ├── CarroController.java        # Endpoints de veículos com @Tag
│   ├── MissaoController.java       # Endpoints de missões com @Tag
│   └── PersonagemController.java   # Endpoints de personagens com @Tag
├── entities/
│   ├── Arma.java                   # Entidade JPA com regras de validação
│   ├── Carro.java                  # Entidade JPA com regras de validação
│   ├── Missao.java                 # Entidade JPA com regras de validação
│   └── Personagem.java             # Entidade JPA com regras de validação
├── repository/
│   ├── ArmaRepository.java         # Interface JpaRepository para Armas
│   ├── CarroRepository.java        # Interface JpaRepository para Veículos
│   ├── MissaoRepository.java       # Interface JpaRepository para Missões
│   └── PersonagemRepository.java   # Interface JpaRepository para Personagens
└── GtaviApplication.java           # Classe principal da aplicação
