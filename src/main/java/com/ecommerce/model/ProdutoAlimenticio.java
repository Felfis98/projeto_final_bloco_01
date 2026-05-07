package com.ecommerce.model;

public class ProdutoAlimenticio extends Produto {

    private String validade;
    private boolean organico;

    public ProdutoAlimenticio(Long id, String nome, String descricao,
                               double preco, int quantidade,
                               String validade, boolean organico) {
        super(id, nome, descricao, preco, quantidade);
        this.validade = validade;
        this.organico = organico;
    }

    public String getValidade() { return validade; }
    public void setValidade(String validade) { this.validade = validade; }

    public boolean isOrganico() { return organico; }
    public void setOrganico(boolean organico) { this.organico = organico; }

    @Override
    public String getCategoria() {
        return "Alimentício";
    }

    @Override
    public String toString() {
        return super.toString() +
               String.format("\n  Validade  : %s\n  Orgânico  : %s\n",
                             validade, organico ? "Sim" : "Não");
    }
}
