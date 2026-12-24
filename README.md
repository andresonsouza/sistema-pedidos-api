# Sistema de Pedidos API (`sistema-pedidos-api`)

API RESTful de um sistema completo de pedidos (e-commerce) desenvolvida em **Java 21** com **Spring Boot 4.2.1**, baseada no curso *Spring Boot, Hibernate, REST, Ionic, JWT, S3, MySQL, MongoDB* do professor **Nelio Alves** na Udemy.

Este repositório tem como objetivo armazenar a implementação do back-end **modernizada** para as versões mais recentes do ecossistema Java e Spring Boot, mantendo a arquitetura em camadas, modelagem UML e regras de negócio propostas no curso.

---

## 🛠️ Tecnologias e Versões Utilizadas

| Tecnologia | Versão neste projeto | Versão original do curso |
| :--- | :--- | :--- |
| **Java** | `21` | `8` |
| **Spring Boot** | `4.2.1` | `2.0.x` / `1.5.x` |
| **Spring Web** | `spring-boot-starter-webmvc` | `spring-boot-starter-web` |
| **Gerenciador de Dependências** | Maven (`mvnw`) | Maven (`mvnw`) |
| **IDE** | IntelliJ IDEA | Eclipse / STS |

*(As demais dependências — JPA/Hibernate, Validation, Security/JWT, MySQL, H2, etc. — serão adicionadas e atualizadas conforme o avanço das aulas.)*

---

## 🔄 Adaptações em relação ao curso original

Por utilizar **Java 21** e **Spring Boot 4.2.1**, algumas adaptações naturais são aplicadas ao longo do desenvolvimento:

* **Pacotes `jakarta.*`:** Substituição de importações legadas `javax.*` (como `javax.persistence` e `javax.validation`) por `jakarta.*`.
* **Starters atualizados:** Uso do `spring-boot-starter-webmvc` e `spring-boot-starter-webmvc-test` no `pom.xml`.
* **Configuração de Segurança (quando aplicável):** Uso de `SecurityFilterChain` no lugar da classe depreciada/removida `WebSecurityConfigurerAdapter`.

---

## 📂 Estrutura de Pacotes

```text
src/main/java/com/sistemapedidos/api
├── resources/           # Controladores REST (endpoints da API)
└── SistemaPedidosApiApplication.java
```

---

## 🚀 Funcionalidades Previstas (Escopo do Curso)

* \[ \] Modelo de domínio e mapeamento objeto-relacional com JPA/Hibernate
* \[ \] Endpoints REST com serialização JSON e tratamento de exceções
* \[ \] Validação de dados e operações CRUD (Categorias, Produtos, Clientes, Pedidos)
* \[ \] Autenticação e autorização com tokens JWT
* \[ \] Envio de e-mails com SMTP
* \[ \] Armazenamento de imagens com Amazon S3
* \[ \] Implantação em nuvem

---

## 💻 Como executar o projeto localmente

### Pré-requisitos

* **Java JDK 21** instalado
* **Maven** (ou utilizar o wrapper `./mvnw` incluso no projeto)

### Passos

1. Clone o repositório:

   ```bash
   git clone https://github.com/andresonsouza/sistema-pedidos-api.git
   ```

2. Acesse a pasta do projeto:

   ```bash
   cd sistema-pedidos-api
   ```

3. Execute a aplicação com o Maven Wrapper:

   * **Linux / macOS / Git Bash:**

     ```bash
     ./mvnw spring-boot:run
     ```
   * **Windows (CMD / PowerShell):**

     ```cmd
     mvnw.cmd spring-boot:run
     ```

---

## 📚 Referência

* **Curso:** [Spring Boot, Hibernate, REST, Ionic, JWT, S3, MySQL, MongoDB](https://www.udemy.com/course/spring-boot-ionic/) — Prof. Nelio Alves (Udemy)
* **Repositório original de referência:** [acenelio/cursomc](https://github.com/acenelio/cursomc)
