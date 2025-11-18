# 🏦 FinRecon API: Processamento em Lotes para Conciliação Financeira

[![Java](https://img.shields.io/badge/Java-17-informational?style=flat&logo=openjdk)](https://www.java.com/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.3.x-informational?style=flat&logo=springboot)](https://spring.io/projects/spring-boot)
[![Spring Batch](https://img.shields.io/badge/Spring_Batch-5.1.x-informational?style=flat&logo=springbatch)](https://spring.io/projects/spring-batch)
[![H2 Database](https://img.shields.io/badge/Database-H2-informational?style=flat&logo=h2)](http://www.h2database.com/html/main.html)

---

## 🎯 Objetivo do Projeto

Este projeto demonstra a construção de um sistema de **Processamento em Lotes (Batch Processing)** para realizar a conciliação e categorização automática de transações financeiras.

Utilizando o **Spring Batch**, a solução implementa o padrão **ETL (Extract, Transform, Load)** para processar grandes volumes de dados de um arquivo CSV, aplicar regras de negócio complexas e persistir os resultados em um banco de dados.

## ✨ Destaques de Engenharia (O que este projeto resolve)

* **Arquitetura Orientada a Lotes:** Implementação completa da arquitetura Spring Batch (Job, Step, ItemReader, ItemProcessor, ItemWriter).
* **Resiliência e Performance:** Uso do padrão *Chunk-Oriented Processing* com *chunk size* configurado para processamento otimizado de grandes arquivos.
* **Qualidade de Dados:** Implementação de um `DefaultLineMapper` explícito para **tratamento de erros de conversão de tipos** (`String` para `Long`/`Double`) em dados sujos/brutos.
* **Lógica de Negócio (ItemProcessor):** Uso de regras de *matching* de strings (keywords) para categorizar transações financeiras (e.g., "UBER" -> "TRANSPORTE", "IFOOD" -> "ALIMENTACAO").

## 💻 Tecnologias Utilizadas

* **Linguagem:** Java 17
* **Framework:** Spring Boot 3.3.x
* **Processamento em Lotes:** Spring Batch
* **Persistência:** Spring Data JPA / Hibernate
* **Banco de Dados:** H2 Database (In-memory, para demonstração)
* **Testes:** Postman (para acionamento via API REST)

---

## ⚙️ Como Executar

### Pré-requisitos
* Java 17+
* Maven ou Gradle
* Um cliente REST (Postman ou cURL)

### 1. Preparação do Arquivo
Certifique-se de que o arquivo de dados `transacoes.csv` está localizado dentro da pasta **`src/main/resources`**.

### 2. Inicialização
1.  Clone o repositório.
2.  Inicie a aplicação Spring Boot (via IDE ou `mvn spring-boot:run`).
3.  Acesse o **H2 Console** em `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:finrecon-db`).

### 3. Acionamento do Job
O Job é disparado via um endpoint REST, simulando um agendamento ou uma chamada externa.

* **Método:** `POST`
* **URL:** `http://localhost:8080/api/batch/start-extrato`

Após a execução, o log do console confirmará o status `[COMPLETED]`, e os dados processados e categorizados estarão visíveis na tabela `TRANSACAO` do H2 Console.
