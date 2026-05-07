package com.ecommerce.controller;

import com.ecommerce.model.Produto;
import com.ecommerce.repository.ProdutoRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ProdutoController implements ProdutoRepository {

    private List<Produto> listaProdutos = new ArrayList<>();
    private Long proximoId = 1L;

    public Long gerarId() {
        return proximoId++;
    }

    // ─── CREATE ───────────────────────────────────────────────
    @Override
    public void cadastrar(Produto produto) {
        if (produto == null)
            throw new IllegalArgumentException("Produto não pode ser nulo.");
        if (produto.getNome() == null || produto.getNome().trim().isEmpty())
            throw new IllegalArgumentException("Nome do produto e obrigatorio.");
        if (produto.getPreco() < 0)
            throw new IllegalArgumentException("Preço não pode ser negativo.");
        if (produto.getQuantidade() < 0)
            throw new IllegalArgumentException("Quantidade não pode ser negativa.");

        listaProdutos.add(produto);
        System.out.println("\n✅ Produto cadastrado com sucesso! ID gerado: " + produto.getId());
    }

    // ─── READ — listar todos ──────────────────────────────────
    @Override
    public List<Produto> listarTodos() {
        if (listaProdutos.isEmpty())
            throw new RuntimeException("Nenhum produto cadastrado.");
        return listaProdutos;
    }

    // ─── READ — buscar por ID ─────────────────────────────────
    @Override
    public Optional<Produto> buscarPorId(Long id) {
        if (id == null || id <= 0)
            throw new IllegalArgumentException("ID inválido.");
        return listaProdutos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    // ─── READ — buscar por nome ───────────────────────────────
    @Override
    public List<Produto> buscarPorNome(String nome) {
        if (nome == null || nome.trim().isEmpty())
            throw new IllegalArgumentException("Nome para busca não pode ser vazio.");
        List<Produto> resultado = listaProdutos.stream()
                .filter(p -> p.getNome().toLowerCase().contains(nome.toLowerCase()))
                .collect(Collectors.toList());
        if (resultado.isEmpty())
            throw new RuntimeException("Nenhum produto encontrado com o nome: " + nome);
        return resultado;
    }

    // ─── UPDATE ───────────────────────────────────────────────
    @Override
    public void atualizar(Produto produto) {
        if (produto == null)
            throw new IllegalArgumentException("Produto não pode ser nulo.");

        Optional<Produto> existente = buscarPorId(produto.getId());
        if (!existente.isPresent())
            throw new RuntimeException("Produto com ID " + produto.getId() + " nao encontrado.");

        listaProdutos.removeIf(p -> p.getId().equals(produto.getId()));
        listaProdutos.add(produto);
        System.out.println("\n✅ Produto atualizado com sucesso!");
    }

    // ─── DELETE ───────────────────────────────────────────────
    @Override
    public void deletar(Long id) {
        Optional<Produto> existente = buscarPorId(id);
        if (!existente.isPresent())
            throw new RuntimeException("Produto com ID " + id + " nao encontrado para exclusao.");

        listaProdutos.removeIf(p -> p.getId().equals(id));
        System.out.println("\n✅ Produto com ID " + id + " removido com sucesso!");
    }

    // ─── Utilitário ───────────────────────────────────────────
    public int totalProdutos() {
        return listaProdutos.size();
    }
}