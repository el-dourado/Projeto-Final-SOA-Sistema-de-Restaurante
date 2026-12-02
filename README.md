# Restaurante SOA — Sistema Distribuído de Gestão de Pedidos

Sistema distribuído desenvolvido em **Java 17** com **Arquitetura Orientada a Serviços (SOA)** para gestão de mesas, categorias, cardápio e pedidos de um restaurante. O projeto adota arquitetura em camadas desacopladas com **Maven multi-módulo**, contratos **SOAP (XSD/WSDL)** com geração automática de stubs via **JAX-WS (Metro)**, persistência relacional em **MySQL** versionada com **Flyway**, servidor de aplicação **Apache Tomcat 10.1**, **BFF HTTP/JSON** público para cardápio, geração de **QR Code** por mesa, cliente desktop em **Java Swing** e servidor dedicado de imagens em **Node.js**.

Projeto final desenvolvido na disciplina de **Arquitetura Orientada a Serviços (SOA)** (Fatec).

---

## Funcionalidades

- **Serviços Web SOAP (Contract-First)**:
  - Definição formal de tipos, mensagens e falhas em `restaurante.xsd` e contratos individuais (`mesa.wsdl`, `categoria.wsdl`, `produto.wsdl` e `pedido.wsdl`).
  - Geração automática das interfaces de serviço e DTOs Java via `wsimport` (`jaxws-maven-plugin`).
  - Exposição de 4 endpoints SOAP (`MesaEndpoint`, `CategoriaEndpoint`, `ProdutoEndpoint` e `PedidoEndpoint`) publicados no Apache Tomcat 10.1.

- **Segurança, Autenticação e Autorização**:
  - Filtro Servlet (`AutenticacaoFilter`) com validação **HTTP Basic Authentication** (decodificação Base64 UTF-8, cabeçalhos `WWW-Authenticate`, `Cache-Control` e `X-Content-Type-Options` e bloqueio `401 Unauthorized`).
  - Controle de acesso por perfil (`ADMIN` e `GARCOM`) em `AutorizacaoSoap`, garantindo que apenas administradores alterem mesas, categorias e produtos.
  - Conversão centralizada de erros de negócio e validação em **SOAP Faults** tipados (`RestauranteFault`).

- **Regras de Negócio e Ciclo Completo do Pedido**:
  - Validação de unicidade de mesas e categorias, bloqueio de exclusão de registros em uso e controle de disponibilidade de produtos.
  - Ciclo completo do pedido (`ABERTO`, `FECHADO`, `CANCELADO`) com congelamento do **preço histórico** do item no momento da inclusão, evitando distorções caso o preço do cardápio seja alterado posteriormente.

- **Persistência em MySQL com Flyway e Testes Automatizados**:
  - Versionamento automático do esquema de banco de dados (`mesas`, `categorias`, `produtos`, `pedidos` e `itens_pedido`) com **Flyway** (`V1__esquema_inicial.sql`).
  - Repositório JDBC (`RepositorioJdbc`) desacoplado por porta de persistência (`PortaPersistencia`).
  - Suíte de testes automatizados com **JUnit 5** (regras de negócio em memória e testes de integração JDBC com banco **H2** em modo MySQL).

- **BFF Público (HTTP/JSON) e QR Code por Mesa**:
  - Endpoint público `/api/cardapio` (`CardapioBffServlet`) que retorna em JSON apenas categorias ativas e produtos disponíveis.
  - Endpoint `/qr?mesa=X` (`QrCodeServlet`) que gera dinamicamente a imagem PNG do QR Code de acesso ao cardápio da mesa usando **ZXing**.

- **Cliente Desktop (Java Swing) e Servidor de Imagens**:
  - **Tela Administrativa (`TelaProdutos`)**: abas para cadastro completo (CRUD) de Mesas, Categorias e Produtos reutilizando o componente genérico `CadastroPanel`.
  - **Tela do Garçom (`TelaGarcom`)**: abertura de pedidos por mesa, inclusão/remoção de itens, cálculo em tempo real e fechamento/cancelamento de pedidos.
  - Execução assíncrona das chamadas SOAP com **`SwingWorker`** (`Janela`), mantendo a interface responsiva durante requisições de rede.
  - **Servidor de Imagens (`servidor-imagens`)**: serviço HTTP em Node.js para hospedagem e upload de imagens dos produtos em `/assets/`.

---

## Tecnologias e Ferramentas Utilizadas

- **Java 17** (Eclipse Temurin JDK 17) e **Apache Maven** (arquitetura multi-módulo)
- **Jakarta EE 10 / JAX-WS (Metro `jaxws-rt` e `jaxws-maven-plugin`)**: Contratos WSDL/XSD, servidor e cliente SOAP
- **Apache Tomcat 10.1**: Container Servlet para publicação do `.war`
- **MySQL 8** + **Flyway**: Banco de dados relacional e migrações versionadas
- **ZXing (`core` e `javase`)**: Geração de QR Codes em PNG
- **Gson**: Serialização JSON no BFF do cardápio
- **Java Swing (`SwingWorker`)**: Interface desktop para Administração e Garçom
- **JUnit 5** e **H2 Database**: Testes unitários e de integração JDBC
- **Node.js**: Servidor local de imagens dos produtos

---

## Estrutura de Pastas do Projeto

```text
restaurante-soap/
├── diagramas/
│   └── fronteiras-soa.mmd                  # Diagrama Mermaid das fronteiras e comunicação SOA
│
├── restaurante-dominio/                    # Núcleo puro: Records e Enums sem dependências externas
│   └── src/main/java/br/com/restaurante/dominio/
│       ├── Categoria.java
│       ├── ItemPedido.java
│       ├── Mesa.java
│       ├── PapelUsuario.java
│       ├── Pedido.java
│       ├── Produto.java
│       └── StatusPedido.java
│
├── restaurante-aplicacao/                  # Casos de uso, portas e exceções de negócio
│   └── src/main/java/br/com/restaurante/aplicacao/
│       ├── AplicacaoRestaurante.java       # Regras de mesas, categorias, produtos e ciclo do pedido
│       ├── PortaPersistencia.java          # Contrato de persistência (inversão de dependência)
│       ├── PortaCredenciais.java           # Contrato de autenticação
│       └── ErroAplicacao.java (+ subclasses de erro e testes JUnit 5)
│
├── restaurante-infraestrutura/             # Adaptador JDBC, Flyway e credenciais externas
│   └── src/main/
│       ├── java/br/com/restaurante/infraestrutura/
│       │   ├── Banco.java                  # Conexão MySQL/H2 e execução do Flyway
│       │   ├── CredenciaisExternas.java    # Validação de credenciais admin/garcom
│       │   └── RepositorioJdbc.java        # Implementação SQL da PortaPersistencia
│       └── resources/db/migration/
│           └── V1__esquema_inicial.sql     # Migração inicial das tabelas no MySQL
│
├── restaurante-contratos/                  # Contratos WSDL/XSD e geração via wsimport
│   └── src/main/resources/wsdl/
│       ├── restaurante.xsd                 # Tipos, DTOs, mensagens e RestauranteFault
│       ├── mesa.wsdl
│       ├── categoria.wsdl
│       ├── produto.wsdl
│       └── pedido.wsdl
│
├── restaurante-servidor/                   # Módulo WAR publicado no Apache Tomcat 10.1
│   └── src/main/
│       ├── java/br/com/restaurante/servidor/
│       │   ├── ContextoAplicacao.java      # Composição da aplicação e migração no startup
│       │   ├── AutenticacaoFilter.java     # Filtro HTTP Basic Authentication
│       │   ├── AutorizacaoSoap.java        # Autorização por papel e conversão em SOAP Fault
│       │   ├── SoapDtos.java               # Mapeamento Domínio -> DTOs SOAP
│       │   ├── MesaEndpoint.java           # Endpoint SOAP /soap/mesas
│       │   ├── CategoriaEndpoint.java      # Endpoint SOAP /soap/categorias
│       │   ├── ProdutoEndpoint.java        # Endpoint SOAP /soap/produtos
│       │   ├── PedidoEndpoint.java         # Endpoint SOAP /soap/pedidos
│       │   ├── QrCodeServlet.java          # Geração de QR Code PNG (/qr)
│       │   └── CardapioBffServlet.java     # BFF público HTTP/JSON (/api/cardapio)
│       └── webapp/WEB-INF/
│           ├── web.xml                     # Registro de listeners, filtros e servlets
│           └── sun-jaxws.xml               # Mapeamento dos endpoints JAX-WS
│
├── restaurante-desktop/                    # Cliente SOAP em Java Swing
│   └── src/main/java/br/com/restaurante/desktop/
│       ├── ConexaoSoap.java                # Cliente JAX-WS com autenticação Basic
│       ├── Janela.java                     # Base JFrame com SwingWorker e diálogo de login
│       ├── CadastroPanel.java              # Painel CRUD genérico reutilizável
│       ├── PainelMesas.java
│       ├── PainelCategorias.java
│       ├── PainelProdutos.java
│       ├── TelaProdutos.java               # Janela Administrativa (main)
│       └── TelaGarcom.java                 # Janela do Garçom (main)
│
├── servidor-imagens/                       # Servidor HTTP Node.js para fotos dos produtos
│   ├── package.json
│   └── server.js
│
└── pom.xml                                 # POM agregador multi-módulo