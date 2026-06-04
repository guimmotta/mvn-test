# Bibliotecas Java com Maven

Projeto simples criado para demonstrar o uso de bibliotecas famosas do Java em um projeto Maven.

## Bibliotecas usadas

- **Jackson Databind**: conversão de objetos Java para JSON e JSON para objetos Java.
- **Google Guava**: utilitários para coleções, listas imutáveis e contagem de elementos.
- **Apache Commons Lang**: utilitários para trabalhar com textos, validações e strings.
- **SLF4J + Logback**: geração de logs da aplicação.
- **JUnit Jupiter**: criação e execução de testes automatizados.
- **JUnit Platform Suite**: criação da classe `AllTests` para executar todos os testes juntos.

## Tecnologias

- Java 17
- Maven
- JUnit 6

## Como rodar o projeto

```bash
mvn clean compile
```

```bash
mvn exec:java
```

## Como rodar os testes

```bash
mvn test
```

Também existe a classe `AllTests`, que agrupa todos os testes do projeto.

## Estrutura principal

```text
src/main/java/br/com/guimmotta/bibliotecas
├── App.java
├── model
│   ├── Cliente.java
│   └── Produto.java
└── service
    ├── ClienteService.java
    ├── ColecaoService.java
    ├── JsonService.java
    └── TextoService.java
```

## Objetivo do projeto

A ideia é mostrar, de forma simples e prática, como bibliotecas externas podem facilitar o desenvolvimento Java no dia a dia.
