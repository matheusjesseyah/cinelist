# 🎬 CineList

**Sistema de gerenciamento de filmes desenvolvido com Java e Spring Boot.**

O CineList é uma aplicação web desenvolvida como atividade prática durante o curso Técnico em Informática do **Senac Tatuapé**. O projeto tem como objetivo aplicar conceitos de desenvolvimento web utilizando Java, Spring Boot e integração com banco de dados.

A aplicação permite cadastrar, visualizar, editar, excluir e pesquisar filmes por título, oferecendo uma interface simples e intuitiva para organizar uma coleção de filmes.

## 🚀 Funcionalidades

- **Cadastrar filmes:** adicionar novos filmes à coleção.
- **Listar filmes:** visualizar todos os filmes cadastrados.
- **Editar filmes:** atualizar as informações de um filme.
- **Excluir filmes:** remover filmes da coleção.
- **Buscar por título:** localizar filmes utilizando parte do nome, sem diferenciar letras maiúsculas e minúsculas.
- **Ordenação:** exibir os filmes em ordem alfabética pelo título.

## 🛠️ Tecnologias utilizadas

| Tecnologia | Utilização |
|---|---|
| Java | Linguagem de programação |
| Spring Boot | Desenvolvimento da aplicação web |
| Spring Data JPA | Persistência e consultas ao banco de dados |
| Hibernate | Mapeamento objeto-relacional (ORM) |
| Thymeleaf | Integração entre Java e HTML |
| HTML5 | Estrutura das páginas |
| CSS3 | Estilização da interface |
| MySQL | Banco de dados relacional |
| Maven | Gerenciamento de dependências |

## 📂 Estrutura do projeto

```text
CineList/
├── src/
│   └── main/
│       ├── java/
│       │   └── br/com/cinelist/
│       │       ├── controller/
│       │       ├── model/
│       │       └── repository/
│       │
│       └── resources/
│           ├── templates/
│           │   └── lista.html
│           └── application.properties
│
├── pom.xml
└── README.md
```

## ⚙️ Como executar o projeto

### Pré-requisitos

- Java JDK instalado.
- MySQL instalado e configurado.
- Maven.
- IDE de sua preferência (IntelliJ IDEA, Eclipse ou VS Code).

### 1. Clone o repositório

```bash
git clone URL_DO_SEU_REPOSITORIO
```

### 2. Configure o banco de dados

Crie um banco de dados MySQL:

```sql
CREATE DATABASE cinelist;
```

Configure as credenciais de acesso ao banco no arquivo `application.properties`.

### 3. Execute a aplicação

Abra o projeto na sua IDE e execute a classe principal do Spring Boot.

### 4. Acesse no navegador

```text
http://localhost:8080/filmes
```

## 📚 Conhecimentos aplicados

Durante o desenvolvimento deste projeto, foram trabalhados conceitos importantes de desenvolvimento de sistemas:

- Programação orientada a objetos com Java.
- Arquitetura em camadas (Controller, Model e Repository).
- Operações CRUD (Create, Read, Update e Delete).
- Integração com banco de dados MySQL.
- Mapeamento objeto-relacional com JPA e Hibernate.
- Criação de consultas utilizando Spring Data JPA.
- Requisições HTTP GET e POST.
- Integração de páginas HTML com Thymeleaf.
- Organização e estruturação de projetos com Spring Boot.

## 🎓 Contexto acadêmico

Projeto desenvolvido como atividade prática durante o curso **Técnico em Informática – Senac Tatuapé**, com o objetivo de aplicar conhecimentos de programação Java, desenvolvimento web, banco de dados e construção de aplicações utilizando Spring Boot.

---

**Desenvolvido por JUNIOR MAGALHAES DE ALCANTARA e Matheus Jade Esseyah**

*Estudante de Tecnologia da Informação | Desenvolvedor Java em formação*

