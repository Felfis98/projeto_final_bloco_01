package com.ecommerce;

import com.ecommerce.controller.ProdutoController;
import com.ecommerce.model.Produto;
import com.ecommerce.model.ProdutoAlimenticio;
import com.ecommerce.model.ProdutoEletronico;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Menu {

    // ─── Códigos ANSI ────────────────────────────────────────
    static final String RESET  = "\u001B[0m";
    static final String BOLD   = "\u001B[1m";
    static final String CYAN   = "\u001B[36m";
    static final String GREEN  = "\u001B[32m";
    static final String YELLOW = "\u001B[33m";
    static final String RED    = "\u001B[31m";
    static final String BLUE   = "\u001B[34m";
    static final String PURPLE = "\u001B[35m";

    static Scanner scanner = new Scanner(System.in);
    static ProdutoController controller = new ProdutoController();

    // ═══════════════════════════════════════════════════════════
    public static void main(String[] args) {

        int opcao = 0;

        do {
            exibirMenu();
            opcao = lerInt("Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    menuCadastrarProduto();
                    break;
                case 2:
                    menuListarProdutos();
                    break;
                case 3:
                    menuBuscarPorId();
                    break;
                case 4:
                    menuBuscarPorNome();
                    break;
                case 5:
                    menuAtualizarProduto();
                    break;
                case 6:
                    menuDeletarProduto();
                    break;
                case 7:
                    resumoEstoque();
                    break;
                case 0:
                    System.out.println(GREEN + "\n Obrigado por usar o sistema. Ate logo!" + RESET);
                    break;
                default:
                    System.out.println(RED + "\n Opcao invalida! Tente novamente." + RESET);
            }

        } while (opcao != 0);

        scanner.close();
    }

 // ─── MENU PRINCIPAL ──────────────────────────────────────
    static void exibirMenu() {

        System.out.print(CYAN + BOLD);

        System.out.println("==================================================");
        System.out.println("            🛒 E-COMMERCE - MENU PRINCIPAL          ");
        System.out.println("==================================================");
        System.out.println(" Desenvolvido por: Fernando Garcia Cabeceiro ");
        System.out.println("==================================================");

        System.out.println(" 1 - Cadastrar Produto");
        System.out.println(" 2 - Listar Todos os Produtos");
        System.out.println(" 3 - Buscar Produto por ID");
        System.out.println(" 4 - Buscar Produto por Nome");
        System.out.println(" 5 - Atualizar Produto");
        System.out.println(" 6 - Deletar Produto");
        System.out.println(" 7 - Resumo do Estoque");
        System.out.println(" 0 - Sair");

        System.out.println("==================================================");

        System.out.print(RESET);
    }

    // ─── 1. CADASTRAR ────────────────────────────────────────
    static void menuCadastrarProduto() {
        System.out.println(PURPLE + BOLD + "\n═══  CADASTRAR PRODUTO  ═══" + RESET);
        System.out.println("Tipo de produto:");
        System.out.println("  " + YELLOW + "1" + RESET + " » Eletrônico");
        System.out.println("  " + YELLOW + "2" + RESET + " » Alimentício");
        int tipo = lerInt("Escolha o tipo: ");

        System.out.print("Nome         : ");
        String nome = scanner.nextLine();

        System.out.print("Descrição    : ");
        String descricao = scanner.nextLine();

        double preco = lerDouble("Preço (R$)   : ");
        int quantidade = lerInt("Quantidade   : ");

        Long id = controller.gerarId();

        try {
            if (tipo == 1) {
                System.out.print("Marca        : ");
                String marca = scanner.nextLine();
                int garantia = lerInt("Garantia (meses): ");
                Produto p = new ProdutoEletronico(id, nome, descricao, preco, quantidade, marca, garantia);
                controller.cadastrar(p);

            } else if (tipo == 2) {
                System.out.print("Validade     : ");
                String validade = scanner.nextLine();
                System.out.print("Orgânico? (s/n): ");
                boolean organico = scanner.nextLine().equalsIgnoreCase("s");
                Produto p = new ProdutoAlimenticio(id, nome, descricao, preco, quantidade, validade, organico);
                controller.cadastrar(p);

            } else {
                System.out.println(RED + "Tipo inválido." + RESET);
            }
        } catch (IllegalArgumentException e) {
            System.out.println(RED + "Erro de validação: " + e.getMessage() + RESET);
        }
    }

    // ─── 2. LISTAR TODOS ─────────────────────────────────────
    static void menuListarProdutos() {
        System.out.println(PURPLE + BOLD + "\n═══  LISTA DE PRODUTOS  ═══" + RESET);
        try {
            List<Produto> lista = controller.listarTodos();
            lista.forEach(System.out::println);
            System.out.println(GREEN + "\nTotal de produtos: " + lista.size() + RESET);
        } catch (RuntimeException e) {
            System.out.println(YELLOW + "⚠  " + e.getMessage() + RESET);
        }
    }

    // ─── 3. BUSCAR POR ID ────────────────────────────────────
    static void menuBuscarPorId() {
        System.out.println(PURPLE + BOLD + "\n═══  BUSCAR POR ID  ═══" + RESET);
        Long id = (long) lerInt("ID do produto: ");
        try {
            Optional<Produto> resultado = controller.buscarPorId(id);
            if (resultado.isPresent()) {
                System.out.println(resultado.get());
            } else {
                System.out.println(YELLOW + "Produto com ID " + id + " não encontrado." + RESET);
            }
        } catch (IllegalArgumentException e) {
            System.out.println(RED + "Erro: " + e.getMessage() + RESET);
        }
    }

    // ─── 4. BUSCAR POR NOME ──────────────────────────────────
    static void menuBuscarPorNome() {
        System.out.println(PURPLE + BOLD + "\n═══  BUSCAR POR NOME  ═══" + RESET);
        System.out.print("Nome para busca: ");
        String nome = scanner.nextLine();
        try {
            List<Produto> resultado = controller.buscarPorNome(nome);
            resultado.forEach(System.out::println);
        } catch (RuntimeException e) {
            System.out.println(YELLOW + "⚠  " + e.getMessage() + RESET);
        }
    }

    // ─── 5. ATUALIZAR ────────────────────────────────────────
    static void menuAtualizarProduto() {
        System.out.println(PURPLE + BOLD + "\n═══  ATUALIZAR PRODUTO  ═══" + RESET);
        Long id = (long) lerInt("ID do produto a atualizar: ");

        try {
            Optional<Produto> existente = controller.buscarPorId(id);
            if (!existente.isPresent()) {
                System.out.println(YELLOW + "Produto não encontrado." + RESET);
                return;
            }

            Produto atual = existente.get();
            System.out.println("Produto atual:" + atual);

            System.out.print("Novo nome (Enter para manter [" + atual.getNome() + "]): ");
            String nome = scanner.nextLine();
            if (nome.isEmpty()) nome = atual.getNome();

            System.out.print("Nova descricao (Enter para manter): ");
            String desc = scanner.nextLine();
            if (desc.isEmpty()) desc = atual.getDescricao();

            System.out.print("Novo preco (0 para manter [" + atual.getPreco() + "]): ");
            double preco = lerDouble("");
            if (preco == 0) preco = atual.getPreco();

            System.out.print("Nova quantidade (-1 para manter [" + atual.getQuantidade() + "]): ");
            int qtd = lerInt("");
            if (qtd == -1) qtd = atual.getQuantidade();

            // Recria o objeto do mesmo tipo com os dados atualizados
            Produto atualizado;
            if (atual instanceof ProdutoEletronico) {
                ProdutoEletronico pe = (ProdutoEletronico) atual;
                System.out.print("Nova marca (Enter para manter [" + pe.getMarca() + "]): ");
                String marca = scanner.nextLine();
                if (marca.isEmpty()) marca = pe.getMarca();
                System.out.print("Nova garantia em meses (0 para manter): ");
                int gar = lerInt("");
                if (gar == 0) gar = pe.getGarantiaMeses();
                atualizado = new ProdutoEletronico(id, nome, desc, preco, qtd, marca, gar);

            } else {
                ProdutoAlimenticio pa = (ProdutoAlimenticio) atual;
                System.out.print("Nova validade (Enter para manter [" + pa.getValidade() + "]): ");
                String val = scanner.nextLine();
                if (val.isEmpty()) val = pa.getValidade();
                System.out.print("Organico? (s/n, Enter para manter): ");
                String org = scanner.nextLine();
                boolean organico = org.isEmpty() ? pa.isOrganico() : org.equalsIgnoreCase("s");
                atualizado = new ProdutoAlimenticio(id, nome, desc, preco, qtd, val, organico);
            }

            controller.atualizar(atualizado);

        } catch (Exception e) {
            System.out.println(RED + "Erro: " + e.getMessage() + RESET);
        }
    }

    // ─── 6. DELETAR ──────────────────────────────────────────
    static void menuDeletarProduto() {
        System.out.println(PURPLE + BOLD + "\n═══  DELETAR PRODUTO  ═══" + RESET);
        Long id = (long) lerInt("ID do produto a deletar: ");
        System.out.print(RED + "Tem certeza? (s/n): " + RESET);
        String conf = scanner.nextLine();
        if (conf.equalsIgnoreCase("s")) {
            try {
                controller.deletar(id);
            } catch (RuntimeException e) {
                System.out.println(RED + "Erro: " + e.getMessage() + RESET);
            }
        } else {
            System.out.println(YELLOW + "Operação cancelada." + RESET);
        }
    }

    // ─── 7. RESUMO ───────────────────────────────────────────
    static void resumoEstoque() {
        System.out.println(PURPLE + BOLD + "\n═══  RESUMO DO ESTOQUE  ═══" + RESET);
        try {
            List<Produto> lista = controller.listarTodos();
            long eletronicos  = lista.stream().filter(p -> p instanceof ProdutoEletronico).count();
            long alimenticios = lista.stream().filter(p -> p instanceof ProdutoAlimenticio).count();
            double valorTotal = lista.stream().mapToDouble(p -> p.getPreco() * p.getQuantidade()).sum();

            System.out.printf(GREEN +
                "\n  Total de produtos  : %d" +
                "\n  Eletrônicos        : %d" +
                "\n  Alimentícios       : %d" +
                "\n  Valor total estoque: R$ %.2f\n" + RESET,
                controller.totalProdutos(), eletronicos, alimenticios, valorTotal);

        } catch (RuntimeException e) {
            System.out.println(YELLOW + "⚠  " + e.getMessage() + RESET);
        }
    }

    // ─── HELPERS ─────────────────────────────────────────────
    static int lerInt(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                int valor = scanner.nextInt();
                scanner.nextLine(); // consome o \n
                return valor;
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println(RED + "Entrada inválida! Digite um número inteiro." + RESET);
            }
        }
    }

    static double lerDouble(String mensagem) {
        while (true) {
            try {
                if (!mensagem.isEmpty()) System.out.print(mensagem);
                double valor = scanner.nextDouble();
                scanner.nextLine();
                return valor;
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println(RED + "Entrada inválida! Digite um número decimal." + RESET);
            }
        }
    }
}