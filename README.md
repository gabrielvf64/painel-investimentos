# 📘 Box Investimentos API

## 🧩 Visão Geral

O **Box Investimentos API** é uma aplicação REST para simulação e gestão de investimentos, permitindo que clientes realizem operações, consultem seu histórico financeiro e recebam recomendações de produtos de acordo com seu perfil de risco.

O projeto foi desenvolvido utilizando **Java 21 e Quarkus**, com foco em organização, persistência de dados, containerização e disponibilização de uma aplicação por meio de infraestrutura baseada em Docker.

Além das funcionalidades de investimentos, o projeto contempla uma estrutura de publicação de aplicação utilizando Docker, Nginx como proxy reverso, domínio local simulado e pipeline de CI/CD com GitHub Actions.

### Funcionalidades

- Cadastrar clientes.
- Avaliar perfil de risco.
- Realizar investimentos e consultar histórico.
- Simular rentabilidade de produtos.
- Obter recomendações de produtos de acordo com o perfil do cliente.

### Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 21 | Linguagem de programação |
| Quarkus | Framework para desenvolvimento da API REST |
| Maven | Gerenciamento de dependências e build |
| SQLite | Banco de dados |
| Docker | Containerização da aplicação |
| Docker Compose | Orquestração dos containers |
| Nginx | Servidor web e proxy reverso |
| GitHub Actions | Automação do pipeline CI/CD |
| GitHub Container Registry (GHCR) | Armazenamento e publicação da imagem Docker |

---

## 🏗️ Arquitetura da Solução

O projeto utiliza uma arquitetura monolítica, na qual as funcionalidades de negócio são centralizadas em uma única aplicação Quarkus.

A aplicação é executada em container Docker e utiliza o Nginx como servidor web e proxy reverso, centralizando o acesso HTTP e encaminhando as requisições para a API.

O SQLite é utilizado para persistência dos dados, com armazenamento em volume Docker para preservar as informações mesmo após a recriação dos containers.

### Componentes da arquitetura

| Componente | Responsabilidade |
|---|---|
| Usuário | Acessar a aplicação por meio do navegador ou cliente HTTP |
| Domínio local | Simular o acesso por um endereço amigável |
| Nginx | Receber as requisições HTTP |
| Proxy reverso | Encaminhar as requisições para o Quarkus |
| Quarkus | Processar as regras de negócio e disponibilizar os endpoints REST |
| SQLite | Armazenar os dados da aplicação |
| Docker | Executar os serviços em containers |
| Docker Compose | Gerenciar os serviços, redes e volumes |
| GitHub Actions | Automatizar testes, build e publicação |
| GHCR | Armazenar a imagem Docker publicada |

### Fluxo de acesso à aplicação

```text
              USUÁRIO
                 |
                 v
    painel-investimentos.local
                 |
                 v
             NGINX
           PORTA 80
                 |
                 v
          PROXY REVERSO
                 |
                 v
             QUARKUS
           PORTA 8080
                 |
                 v
              SQLITE
                 |
                 v
        VOLUME PERSISTENTE
```

### Fluxo de CI/CD

```text
          DESENVOLVEDOR
                |
                v
          GITHUB PUSH
                |
                v
         GITHUB ACTIONS
                |
                v
         JAVA 21 + MAVEN
                |
                v
         BUILD E TESTES
                |
                v
           DOCKER BUILD
                |
                v
               GHCR
        (Imagem publicada)
```

---

## 🚀 Como executar localmente

### 1. Pré-requisitos

Para executar o projeto, são necessários:

- Java 21.
- Maven (opcional, pois o projeto disponibiliza Maven Wrapper).
- Docker Desktop instalado e em execução.
- Git.
- Navegador ou cliente HTTP, como Postman.

### 2. Clonar o repositório

```bash
git clone <URL_DO_REPOSITORIO>
```

Entrar no diretório:

```bash
cd painel-de-investimentos
```

### 3. Subir a aplicação com Docker Compose

Execute:

```bash
docker compose up -d --build
```

O Docker Compose será responsável por construir e iniciar os containers necessários para execução da aplicação.

Para verificar os containers:

```bash
docker compose ps
```

Para acompanhar os logs:

```bash
docker compose logs -f
```

### 4. Acessar a aplicação

Após a inicialização dos containers, a API estará disponível pelo domínio local configurado:

```text
http://painel-investimentos.local
```

A documentação Swagger UI poderá ser acessada em:

```text
http://painel-investimentos.local/q/swagger-ui/
```

O acesso direto pela porta da aplicação, quando disponibilizado pela configuração Docker, poderá ser realizado em:

```text
http://localhost:8080/q/swagger-ui/
```

---

## 🌐 Configuração do domínio local

Para simular a utilização de um domínio próprio, foi definido o endereço:

```text
painel-investimentos.local
```

A resolução do domínio é realizada localmente por meio do arquivo `hosts`, dispensando a contratação de um domínio público.

### Windows

Editar o arquivo:

```text
C:\Windows\System32\drivers\etc\hosts
```

Adicionar:

```text
127.0.0.1 painel-investimentos.local
```

### Linux / macOS

Editar:

```bash
sudo nano /etc/hosts
```

Adicionar:

```text
127.0.0.1 painel-investimentos.local
```

Após a configuração, o navegador poderá acessar a aplicação utilizando o domínio simulado.

**Observação:** essa configuração é válida apenas na máquina em que o arquivo `hosts` foi alterado.

---

## 🌐 Nginx e Proxy Reverso

O Nginx é utilizado como servidor web e proxy reverso da aplicação.

Sua responsabilidade é receber as requisições HTTP na porta 80 e encaminhá-las internamente para o serviço Quarkus, executado na porta 8080.

Essa abordagem oferece:

- Centralização do acesso HTTP.
- Separação entre servidor web e aplicação.
- Comunicação interna entre containers.
- Possibilidade de evolução para HTTPS.
- Maior flexibilidade para futuras configurações de infraestrutura.

O usuário acessa a aplicação pelo domínio configurado, enquanto o Nginx realiza o encaminhamento das requisições para a API.

---

## 🐳 Docker e Docker Compose

A aplicação utiliza Docker para padronizar seu ambiente de execução e Docker Compose para orquestrar os serviços.

A infraestrutura contempla:

- Container da aplicação Quarkus.
- Container do servidor Nginx.
- Rede interna para comunicação entre serviços.
- Volume persistente para armazenamento do banco SQLite.

### Persistência dos dados

O SQLite utiliza armazenamento persistente por meio de volume Docker.

Dessa forma, os dados cadastrados não são perdidos simplesmente porque os containers foram parados ou recriados.

Para encerrar os serviços:

```bash
docker compose down
```

Para iniciar novamente:

```bash
docker compose up -d
```

**Importante:** não utilizar `docker compose down -v` quando desejar preservar os dados armazenados no volume.

---

## 📦 CI/CD — Integração e Entrega Contínua

O projeto utiliza **GitHub Actions** para automatizar o processo de integração contínua e publicação da imagem Docker.

O pipeline é executado a partir de eventos de `push` e `pull_request` na branch `projeto-ada`.

### Etapas do pipeline

**1. Build e testes**

- Checkout do código-fonte.
- Configuração do ambiente Java 21.
- Configuração do cache Maven.
- Compilação da aplicação.
- Execução dos testes automatizados.

**2. Construção e publicação da imagem Docker**

Após a conclusão bem-sucedida dos testes, o pipeline executa:

- Configuração do Docker Buildx.
- Autenticação no GitHub Container Registry.
- Geração de metadados e tags da imagem.
- Construção da imagem Docker.
- Publicação da imagem no GHCR.

A publicação ocorre exclusivamente em eventos de `push` na branch `projeto-ada`.

### Tags da imagem

O pipeline gera duas identificações para a imagem:

- `latest`: identifica a versão mais recente publicada.
- `sha`: identifica a versão correspondente ao commit utilizado no build.

### Benefícios da automação

- Redução de etapas manuais.
- Identificação antecipada de falhas.
- Execução automatizada dos testes.
- Padronização do processo de build.
- Disponibilização da imagem Docker em um registry.

---

## 📮 Principais endpoints

### 👤 Cliente

- `POST /clientes` → Cadastrar novo cliente.

### 📈 Simulações

- `POST /simulacoes/simular-investimento` → Simular investimento.
- `GET /simulacoes` → Listar todas as simulações.
- `GET /simulacoes/por-produto-dia?dataInicio=YYYY-MM-DD&dataFim=YYYY-MM-DD&produto=XYZ` → Listar simulações por produto e dia.

### 💰 Investimentos

- `POST /investimentos` → Realizar investimento.
- `GET /investimentos/{clienteId}` → Listar histórico de investimentos de um cliente.

### 📊 Perfil de Risco

- `GET /perfil-risco/{clienteId}` → Avaliar perfil de risco de um cliente.

### 🎯 Produtos Recomendados

- `GET /produtos-recomendados/{clienteId}` → Obter lista de produtos recomendados para o perfil do cliente.

---

## 🧪 Testes

O projeto possui testes automatizados utilizando a estrutura de testes do Quarkus.

Para executar os testes localmente:

```bash
./mvnw test
```

Para executar a verificação completa do Maven:

```bash
./mvnw clean verify
```

O pipeline do GitHub Actions também executa a compilação e os testes automaticamente.

---

## 📦 Postman

Você pode importar a coleção de testes da API no Postman utilizando o arquivo disponibilizado no repositório:

👉 [Download da coleção para Postman](./docs/painel-de-investimentos.postman_collection.json)

### Como importar no Postman

1. Abra o Postman.
2. Clique em Import.
3. Escolha a opção Upload File.
4. Selecione o arquivo `painel-de-investimentos.postman_collection.json`.
5. Clique em Import.

A coleção inclui exemplos de cadastro de cliente, simulação, perfil de risco e investimentos.

---

## 📝 Decisões técnicas

As tecnologias foram escolhidas considerando simplicidade, desempenho, facilidade de manutenção e adequação aos objetivos acadêmicos.

**Java 21:** utilizado por ser uma versão LTS, oferecendo estabilidade e recursos modernos da linguagem.

**Quarkus:** escolhido por sua integração com Java, suporte a APIs REST e otimização para execução em containers.

**Maven:** responsável pelo gerenciamento de dependências, compilação e execução dos testes.

**SQLite:** escolhido por ser um banco de dados leve, embarcado e que dispensa a necessidade de um servidor de banco de dados independente.

**Docker:** utilizado para padronizar o ambiente de execução e facilitar a distribuição da aplicação.

**Docker Compose:** escolhido para simplificar a orquestração dos containers e o gerenciamento de redes e volumes.

**Nginx:** utilizado como servidor web e proxy reverso, centralizando o acesso HTTP e encaminhando as requisições para a aplicação.

**GitHub Actions:** utilizado para automatizar a integração contínua, execução dos testes, construção e publicação da imagem Docker.

**GitHub Container Registry:** utilizado para armazenar e disponibilizar a imagem Docker gerada pelo pipeline.

**Domínio local:** a utilização do arquivo `hosts` permite simular a resolução de um domínio sem necessidade de contratar um serviço de DNS público.

---

## 🎯 Objetivo acadêmico

Este projeto também atende aos objetivos do trabalho **Projeto 1 — Meu Negócio na Nuvem**, demonstrando a publicação de uma aplicação utilizando tecnologias de containerização, servidor web, proxy reverso, domínio simulado e automação CI/CD.

A solução demonstra a integração entre desenvolvimento de software e infraestrutura, aproximando o processo de execução e distribuição da aplicação de um cenário real de publicação na nuvem.