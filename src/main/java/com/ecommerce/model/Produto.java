package com.ecommerce.model;

public abstract class Produto {

    private Long id;
    private String nome;
    private String descricao;
    private double preco;
    private int quantidade;

    public Produto(Long id, String nome, String descricao, double preco, int quantidade) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    // Método abstrato — cada subclasse define sua categoria
    public abstract String getCategoria();

    @Override
    public String toString() {
        return String.format(
            "\n╔══════════════════════════════════════╗" +
            "\n  ID        : %d" +
            "\n  Nome      : %s" +
            "\n  Descrição : %s" +
            "\n  Categoria : %s" +
            "\n  Preço     : R$ %.2f" +
            "\n  Estoque   : %d unidade(s)" +
            "\n╚══════════════════════════════════════╝",
            id, nome, descricao, getCategoria(), preco, quantidade
        );
    }
}
