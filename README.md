# Sistema de Pedidos API 🚀

Repositório criado para armazenar o código e acompanhar a evolução do projeto desenvolvido durante o curso **"Spring Boot, Hibernate, REST, Ionic, JWT, S3, MySQL, MongoDB"**, ministrado pelo professor **Nelio Alves** na Udemy.

> **Nota:** No curso, o projeto base é chamado de `cursomc`, e nesta implementação pessoal o repositório está estruturado como `sistema-pedidos-api` (pacote base `com.sistemapedidos.api`).

---

## 📋 Sobre o Projeto

Trata-se de uma aplicação **Full Stack** completa de um sistema de pedidos (e-commerce), abrangendo desde o design UML até o deploy na nuvem.

### Principais Funcionalidades

* 🔐 Autenticação e autorização de usuários com tokens **JWT**
* 👤 Cadastro de usuários e tela de perfil com envio de foto (câmera ou galeria)
* 🛒 Fluxo completo de navegação e carrinho de compras
* 📦 Fluxo de fechamento de pedido com envio de e-mail de confirmação
* 🖼️ Armazenamento de imagens em nuvem com **Amazon S3**

---

## 🛠️ Tecnologias Utilizadas

### Back-end

* **Java** & **Spring Boot** (2.0.x / 1.5.x)
* **JPA / Hibernate** (mapeamento objeto-relacional)
* **Spring Data** (acesso a dados)
* **MySQL** (banco de dados relacional)
* **MongoDB** (projeto bônus NoSQL)
* **Spring Security** & **JWT** (autenticação e autorização)
* **JavaMail / SMTP do Google** (envio de e-mails)
* **Amazon S3** (armazenamento de imagens)
* **Maven** (gerenciamento de dependências)
* **Heroku** (implantação na nuvem)

### Front-end (Aplicativo)

* **Ionic 3** & **Angular 5**
* Arquitetura MVC, Reactive Forms, Interceptors e Local Storage
* Recursos nativos: câmera, galeria, paginação (infinite scroll), loading e refresher
* Build para Android / publicação na Google Play Store

---

## 📂 Estrutura de Pacotes (Back-end)

O código-fonte da API está organizado em camadas dentro de `src/main/java/com/sistemapedidos/api`:

* `resources` — Controladores REST (endpoints da API)
* `domain` — Modelos de domínio e entidades JPA *(criado ao longo do curso)*
* `repositories` — Camada de acesso a dados com Spring Data *(criado ao longo do curso)*
* `services` — Regras de negócio e casos de uso *(criado ao longo do curso)*
* `dto` — Objetos de transferência de dados *(criado ao longo do curso)*
* `security` / `config` — Configurações de segurança, JWT, S3 e perfis *(criado ao longo do curso)*

---

## 🚀 Como Executar o Projeto Localmente

### Pré-requisitos

* **Java JDK** (8 ou superior)
* **Maven** (ou utilizar o wrapper `./mvnw` já incluso no projeto)
* IDE de sua preferência (IntelliJ IDEA, Eclipse/STS ou VS Code)

### Passos

1. Clone o repositório:

   ```bash
   git clone https://github.com/SEU-USUARIO/sistema-pedidos-api.git
   ```
2. Acesse a pasta do projeto:

   ```bash
   cd sistema-pedidos-api
   ```
3. Execute a aplicação via Maven:

   ```bash
   ./mvnw spring-boot:run
   ```

   *(No Windows, você pode usar `mvnw.cmd spring-boot:run`)*

---

## 📚 Referência do Curso

* **Curso:** Spring Boot, Hibernate, REST, Ionic, JWT, S3, MySQL, MongoDB
* **Instrutor:** [Nelio Alves](https://www.udemy.com/course/spring-boot-ionic/)
* **Repositório de referência do instrutor:** `acenelio/cursomc`
* **Metodologia:** Cada commit neste repositório acompanha o progresso feito em cada aula do curso.

---

## 👤 Autor

Feito com dedicação durante os estudos de desenvolvimento Full Stack com Java e Spring Boot.