package com.ecommerce.model;

public class ProdutoEletronico extends Produto {

    private String marca;
    private int garantiaMeses;

    public ProdutoEletronico(Long id, String nome, String descricao,
                              double preco, int quantidade,
                              String marca, int garantiaMeses) {
        super(id, nome, descricao, preco, quantidade);
        this.marca = marca;
        this.garantiaMeses = garantiaMeses;
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public int getGarantiaMeses() { return garantiaMeses; }
    public void setGarantiaMeses(int garantiaMeses) { this.garantiaMeses = garantiaMeses; }

    @Override
    public String getCategoria() {
        return "Eletrônico";
    }

    @Override
    public String toString() {
        return super.toString() +
               String.format("\n  Marca     : %s\n  Garantia  : %d mês(es)\n", marca, garantiaMeses);
    }
}
