<div align="center">

# ⚡ Electronics — Sistema de Gestão de Produtos

**CRUD completo com Spring Boot MVC, Thymeleaf e Bean Validation**

[![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5-6DB33F?style=for-the-badge&logo=spring&logoColor=white)](https://spring.io/projects/spring-boot)
[![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3-005F0F?style=for-the-badge&logo=thymeleaf&logoColor=white)](https://www.thymeleaf.org/)
[![Bootstrap](https://img.shields.io/badge/Bootstrap-5.3-7952B3?style=for-the-badge&logo=bootstrap&logoColor=white)](https://getbootstrap.com/)

</div>

---

## 📋 Sobre o Projeto

Sistema web de gestão de produtos eletrônicos que implementa um **CRUD completo** (Create, Read, Update, Delete) utilizando a arquitetura **MVC (Model-View-Controller)** do Spring Framework.

O projeto demonstra domínio em conceitos essenciais do desenvolvimento back-end com Java:

- **Arquitetura MVC** com separação clara entre Model, View e Controller
- **Template Engine** com Thymeleaf para renderização server-side
- **Validação de dados** com Bean Validation (Jakarta Validation)
- **Tratamento de erros** com feedback visual ao usuário
- **Interface responsiva** com Bootstrap 5 e CSS customizado

---

## 🚀 Funcionalidades

| Funcionalidade | Descrição |
|---|---|
| ✅ **Criar Produto** | Formulário com validação completa de campos |
| ✅ **Listar Produtos** | Tabela responsiva com dados formatados |
| ✅ **Editar Produto** | Formulário preenchido com dados existentes |
| ✅ **Excluir Produto** | Modal de confirmação antes da exclusão |
| ✅ **Validação Server-Side** | `@NotBlank`, `@NotNull`, `@Min` com mensagens em português |
| ✅ **Feedback Visual** | Campos com erro ficam destacados em vermelho |
| ✅ **Destaque de Estoque Zero** | Produtos sem estoque são sinalizados visualmente |
| ✅ **Preço Formatado** | Valores exibidos com 2 casas decimais (R$) |

---

## 🛠️ Tecnologias Utilizadas

**Back-end:**
- Java 21
- Spring Boot 3.5
- Spring MVC (`@Controller`, `@GetMapping`, `@PostMapping`)
- Jakarta Bean Validation (`@Valid`, `@NotBlank`, `@Min`)
- Thymeleaf (template engine)
- Maven (gerenciamento de dependências)

**Front-end:**
- HTML5 semântico
- Bootstrap 5.3
- CSS3 customizado (design system com variáveis CSS)
- Font Awesome 6
- Google Fonts (Inter)
- JavaScript vanilla (modal de exclusão)

---

## 📁 Estrutura do Projeto

```
src/main/java/
├── com/
│   └── Produto.java                    # Model — Entidade com Bean Validation
└── com/example/project/mvc/
    ├── Application.java                # Classe principal (Spring Boot)
    └── HomeController.java             # Controller — Rotas CRUD

src/main/resources/
├── templates/
│   └── index.html                      # View — Interface Thymeleaf
└── static/
    └── produto.css                     # Estilos customizados
```

---

## 🏗️ Arquitetura MVC

```
┌─────────────────────────────────────────────────────────────────┐
│                        NAVEGADOR                                 │
│  GET /  →  POST /salvarProduto  →  GET /editarProduto/{id}      │
└───────────────────────────┬─────────────────────────────────────┘
                            │
                   ┌────────▼────────┐
                   │   CONTROLLER    │    HomeController.java
                   │  @GetMapping    │    Recebe requisições HTTP
                   │  @PostMapping   │    Processa lógica de negócio
                   │  @Valid         │    Valida dados de entrada
                   └────────┬────────┘
                            │
              ┌─────────────┼─────────────┐
              │                           │
     ┌────────▼────────┐        ┌────────▼────────┐
     │     MODEL        │        │      VIEW        │
     │  Produto.java    │        │   index.html     │
     │  @NotBlank       │        │   Thymeleaf      │
     │  @Min            │        │   th:field        │
     │  @NotNull        │        │   th:errors       │
     └─────────────────┘        └──────────────────┘
```

---

## ⚙️ Como Executar

### Pré-requisitos
- **Java 21** (ou superior)
- **Maven** (ou use o wrapper `mvnw` incluso)

### Passos

```bash
# 1. Clone o repositório
git clone https://github.com/seu-usuario/electronics-crud.git
cd electronics-crud

# 2. Execute a aplicação
./mvnw spring-boot:run

# 3. Acesse no navegador
# http://localhost:8080
```

> 💡 No Windows, use `mvnw.cmd` ao invés de `./mvnw`

---

## 📸 Screenshots

### Tela Principal — Lista de Produtos
Tabela responsiva com ações de editar e excluir, badges de categoria e indicador visual de estoque.

### Formulário com Validação
Campos com validação server-side exibem mensagens de erro em português diretamente no formulário.

### Modal de Confirmação
Exclusão protegida com modal de confirmação para evitar remoções acidentais.

---

## 🧠 Conceitos Demonstrados

Este projeto demonstra conhecimento prático em:

- **Spring MVC** — Ciclo completo de requisição/resposta com `@Controller`
- **Thymeleaf** — Binding bidirecional com `th:object` e `th:field`
- **Bean Validation** — Validação declarativa com anotações Jakarta
- **PRG Pattern** — Post/Redirect/Get para evitar resubmissão de formulários
- **Error Handling** — `BindingResult` para tratar erros de validação elegantemente
- **REST-like URLs** — `@PathVariable` para rotas dinâmicas (`/editarProduto/{id}`)

---

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

---

<div align="center">

**Feito com ☕ e Spring Boot**

</div>
