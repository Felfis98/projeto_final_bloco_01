# 🛒 projeto_final_bloco_01 — E-Commerce em Java

Projeto final do Bloco 01 — sistema de gerenciamento de produtos para e-commerce,
desenvolvido em Java com POO, Collections e Exceptions.

---

## 📁 Estrutura do Projeto

```
projeto_final_bloco_01/
└── src/main/java/com/ecommerce/
    ├── Menu.java                          ← Classe Principal (menu colorido + interação)
    ├── model/
    │   ├── Produto.java                   ← Classe Abstrata (superclasse)
    │   ├── ProdutoEletronico.java         ← Classe Filha (herança)
    │   └── ProdutoAlimenticio.java        ← Classe Filha (herança)
    ├── repository/
    │   └── ProdutoRepository.java         ← Interface CRUD
    └── controller/
        └── ProdutoController.java         ← Implementa Repository (Collections + Exceptions)
```

---

## ✅ Requisitos Atendidos

| Requisito                          | Implementação                                      |
|------------------------------------|----------------------------------------------------|
| Classe Abstrata                    | `Produto.java`                                     |
| Herança (classe filha)             | `ProdutoEletronico` e `ProdutoAlimenticio`         |
| Menu colorido na classe principal  | `Menu.java` com cores ANSI                         |
| Variáveis, E/S, Condicionais, Loops| `Menu.java`                                        |
| Polimorfismo / Sobrecarga          | `toString()` sobrescrito em cada subclasse         |
| Classe Abstrata + Interface        | `Produto` (abstract) + `ProdutoRepository` (interface) |
| Collections                        | `ArrayList<Produto>` + Streams em `ProdutoController` |
| Exceptions                         | `IllegalArgumentException` + `RuntimeException`   |
| CRUD completo                      | Cadastrar / Listar / Buscar / Atualizar / Deletar  |

---

## 🌿 Branches e Git Workflow

```bash
# 1. Criar repositório no GitHub chamado projeto_final_bloco_01
# 2. Clonar e configurar localmente
git clone https://github.com/<seu-usuario>/projeto_final_bloco_01.git
cd projeto_final_bloco_01

# Branch Main — commit inicial
git add .
git commit -m "chore: estrutura inicial do projeto"
git push origin main

# Branch Menu
git checkout -b Menu
# → Adicionar Menu.java (variáveis, E/S, condicionais, laços)
git add .
git commit -m "feat: menu principal colorido com laços e condicionais"
git push origin Menu

# Branch Model_Repository
git checkout -b Model_Repository
# → Adicionar model/ e repository/
git add .
git commit -m "feat: classes model (Produto abstrata + filhas) e interface repository"
git push origin Model_Repository

# Branch Controller
git checkout -b Controller
# → Adicionar controller/ProdutoController.java
git add .
git commit -m "feat: controller com CRUD usando Collections e Exceptions"
git push origin Controller

# Branch Features (opcional — extras)
git checkout -b Features
# → Adicionar funcionalidades extras (resumo estoque, busca por nome etc.)
git add .
git commit -m "feat: resumo de estoque e busca por nome"
git push origin Features
```

---

## ▶️ Como Executar no STS (Spring Tool Suite)

1. **File → New → Java Project** — nome: `projeto_final_bloco_01`
2. Copiar as pastas `src/main/java/com/ecommerce/` para o projeto
3. Botão direito em `Menu.java` → **Run As → Java Application**

---

## 🛠️ Funcionalidades do Menu

```
╔══════════════════════════════════════════╗
║       🛒  E-COMMERCE  —  MENU PRINCIPAL  ║
╠══════════════════════════════════════════╣
║  1 » Cadastrar Produto                   ║
║  2 » Listar Todos os Produtos            ║
║  3 » Buscar Produto por ID               ║
║  4 » Buscar Produto por Nome             ║
║  5 » Atualizar Produto                   ║
║  6 » Deletar Produto                     ║
║  7 » Resumo do Estoque                   ║
║  0 » Sair                                ║
╚══════════════════════════════════════════╝
```

---

## 📌 Extras Implementados

- ✅ Menu colorido com códigos ANSI
- ✅ Dois tipos de produto (Eletrônico e Alimentício)
- ✅ Busca por nome com `Stream` + `filter`
- ✅ Resumo do estoque (quantidade por categoria + valor total)
- ✅ Validação de entrada com tratamento de `InputMismatchException`
- ✅ Confirmação antes de deletar

---

*Desenvolvido para o projeto final do Bloco 01 — Generation Brasil*
