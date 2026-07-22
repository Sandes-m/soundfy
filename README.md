# Soundfy - Catálogo Musical Inteligente 

---

## 📋 Visão Geral do Projeto / Project Overview
    
    O Soundfy é uma aplicação de catálogo musical via linha de comando (CLI), desenvolvida em Java 
    com o framework Spring Boot e integrada ao banco de dados relacional PostgreSQL. A aplicação 
    realiza chamadas paralelas e assíncronas à inteligência artifcial Google Gemini (via SDK oficial) 
    para enriquecer os dados em tempo real.

    EN: Soundfy is a command-line interface (CLI) music catalog application, developed in Java with
    the Spring Boot framework and integrated with a PostgreSQL relational database. The application
    utilizes asynchronous and parallel AI calls to the Google Gemini API (via the official SDK) to 
    enrich data in real-time.

**Objetivo (Objective):** Implementar a integração de um banco de dados relacional **(PostgreSQL),** 
aplicando conceitos de persistência **(JPQL, Derived Queries, Enums)** aprendidos em aula, e práticas de
desenvolvimento **(AI Integration, Chamada Assíncrona Paralela)** pesquisadas por fora, visando atingir padrões mais profissionais
 no projeto.

---

## 🧱 Estrutura do Projeto / Project Structure

A aplicação foi desenvolvida utilizando o ecossistema do **Spring Boot (Java 21),** adotando a estrutura padrão de diretórios
gerenciada pelo **Maven (pom.xml).** O código-fonte está organizado em pacotes lógicos focados na **separação de responsabilidades
(SRP),** facilitando a manutenção e a legibilidade do sistema.

````text
soundfy/
├── src/
│   ├── main/
│   │   ├── java/com/sandes/soundfy/
│   │   │   ├── controller/
│   │   │   │   └── CliController.java
│   │   │   │
│   │   │   ├── exception/
│   │   │   │   └── EnvVarNotFoundException.java
│   │   │   │
│   │   │   ├── model/
│   │   │   │   ├── Artista.java
│   │   │   │   ├── Genero.java
│   │   │   │   └── Musica.java
│   │   │   │
│   │   │   ├── repository/
│   │   │   │   ├── ArtistaRepository.java
│   │   │   │   └── MusicaRepository.java
│   │   │   │
│   │   │   ├── service/
│   │   │   │   ├── AiClient.java
│   │   │   │   ├── ArtistaService.java
│   │   │   │   └── MusicaService.java
│   │   │   │
│   │   │   ├── utils/
│   │   │   │   ├── JsonService.java
│   │   │   │   └── JsonServiceImpl.java
│   │   │   │
│   │   │   └── SoundfyApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/com/sandes/soundfy/
│           └── SoundfyApplicationTests.java
│
├── pom.xml
└── README.md
````

---

## 🛠️ Tecnologias e Ferramentas / Tecnologies & Tools

| Linguagem | Framework | Gerenciador de Dependências | Controle de Versão | Ferramentas de Apoio |
| :---: | :---: | :---: | :---: |:---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------:|
| ![Java](https://img.shields.io/badge/Java%2021-ED8B00?style=flat-square&logo=openjdk&logoColor=white) | ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?style=flat-square&logo=springboot&logoColor=white) | ![Apache Maven](https://img.shields.io/badge/Apache%20Maven-C71A36?style=flat-square&logo=apachemaven&logoColor=white) | ![Git](https://img.shields.io/badge/Git-F05032?style=flat-square&logo=git&logoColor=white) | ![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=flat-square&logo=postgresql&logoColor=white) ![Jackson JSON](https://img.shields.io/badge/Jackson%20JSON-000000?style=flat-square&logo=json&logoColor=white) ![Google Gemini](https://img.shields.io/badge/Google%20Gemini-4285F4?style=flat-square&logo=googlegemini&logoColor=white) ![Antigravity (AI)](https://img.shields.io/badge/Antigravity%20(AI)-7F3FBF?style=flat-square&logo=googlegemini&logoColor=white) |

---

## 🧠 Lições de Arquitetura e Crescimento (What I learned)

Desenvolvi o Soundfy para consolidar meus conhecimentos em banco de dados relacionais e construir funcionalidades
inteligentes enquanto aprendo mais sobre Inteligência Artificial no processo.

### 1. Programação Paralela e Assíncrona (CompletableFuture)
Para otimizar o tempo de resposta da aplicação nas chamadas à API do Gemini, implementei concorrência utilizando **`CompletableFuture.supplyAsync`**. Com isso, dados independentes do artista (Biografia, Gênero Musical e Foto) são buscados simultaneamente em segundo plano, reduzindo o tempo total de resposta.

### 2. Integração com Banco de Dados Relacional (Spring Data JPA & PostgreSQL)
Substituí o armazenamento temporário na memória por um banco relacional robusto. Aprendi a modelar relacionamentos entre tabelas no ecossistema JPA (mapeamento `@OneToMany` e `@ManyToOne` com cascateamento), além de construir consultas customizadas usando **JPQL com `JOIN`** e **Derived Queries** inteligentes (`findByNomeIgnoreCase`).

### 3. Integração Prática com APIs de IA e Engenharia de Prompt
Fiz a integração direta com o SDK oficial da Google GenAI. Compreendi a importância de restringir o formato de saída do modelo (como instruir a IA a limitar respostas a 250 caracteres para evitar estouro de colunas de banco de dados ou formatar respostas estritamente em listas JSON para parsing seguro do Jackson).

---

## 💻 Contatos / Contacts

| Network Profile | E-mail | Social Profile |
|------------------|------------------|------------------|
| [![LinkedIn](https://img.shields.io/badge/LinkedIn-0A66C2?style=flat&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/paulo-m-sandes-51742422b) | [![Gmail](https://img.shields.io/badge/Gmail-EFEFEF?style=flat&logo=gmail&logoColor=555555)](mailto:paulohenriquesandes@gmail.com) | [![Instagram](https://img.shields.io/badge/Instagram-E1306C?style=flat&logo=instagram&logoColor=white)](https://www.instagram.com/sandes_xz) |

---

## 🚀 Teste o Projeto / Test the Project

````text
1. Clone o repositório:
   git clone https://github.com/seu-usuario/soundfy.git
   
2. Entre na pasta do projeto:
   cd soundfy
   
3. Compile e construa o projeto (Java 21+):
   # No Windows (PowerShell) ou Linux/macOS:
   ./mvnw clean package

   # No Windows (Prompt de Comando CMD):
   mvnw.cmd clean package
   
4. Execute o sistema:
   java -jar target/soundmatch-0.0.1-SNAPSHOT.jar
   
# Observações importantes
- Configure as variáveis de ambiente `GEMINI_API_KEY`, e as demais do properties antes de rodar.
````