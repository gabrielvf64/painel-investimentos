# 📘 Box Investimentos API

## 🧩 Visão Geral

Este projeto é uma **API REST para simulações e gestão de investimentos**, que permite:

- Cadastrar clientes
- Avaliar perfil de risco
- Realizar investimentos e consultar histórico
- Simular rentabilidade de produtos
- Obter recomendações de produtos de acordo com o perfil

- Desenvolvido com **Quarkus** e **Java 21**
- Utiliza **SQLite** como banco principal via Docker Compose
- Expõe documentação da API em:  
  👉 http://localhost:8080/q/swagger-ui/ (após subir localmente)

---

## 🚀 Como executar localmente

### 1. Pré-requisitos

- Java 17
- Maven
- [Docker Desktop](https://www.docker.com/products/docker-desktop) instalado e em execução

### 2. Subir e rodar o projeto com Docker Compose

```bash
  docker-compose up -d
```

Isso iniciará a aplicação em modo desenvolvimento na porta 8080.

## 📮 Principais endpoints

### 👤 Cliente

- POST /clientes → Cadastrar novo cliente

### 📈 Simulações

- POST /simulacoes/simular-investimento → Simular investimento
- GET /simulacoes → Listar todas as simulações
- GET /simulacoes/por-produto-dia?dataInicio=YYYY-MM-DD&dataFim=YYYY-MM-DD&produto=XYZ → Listar simulações por produto e
  dia

### 💰 Investimentos

- POST /investimentos → Realizar investimento
- GET /investimentos/{clienteId} → Listar histórico de investimentos de um cliente

### 📊 Perfil de Risco

- GET /perfil-risco/{clienteId} → Avaliar perfil de risco de um cliente

### 🎯 Produtos Recomendados

- GET /produtos-recomendados/{clienteId} → Obter lista de produtos recomendados para o perfil do cliente

---

## 🧪 Testes

Para rodar os testes:

./mvnw test

---

## 📦 Postman

Você pode importar a coleção de testes da API no Postman usando o link abaixo:

👉 [Download da coleção para Postman](./docs/painel-de-investimentos.postman_collection.json)

### Como importar no Postman:

1. Abra o Postman
2. Clique em Import
3. Escolha a aba Link ou Upload File
4. Cole o link acima ou selecione o arquivo .json baixado
5. Clique em Import

> A coleção inclui exemplos de cadastro de cliente, simulação, perfil de risco e investimentos.

---
