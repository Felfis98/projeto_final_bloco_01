package com.ecommerce.repository;

import com.ecommerce.model.Produto;
import java.util.List;
import java.util.Optional;

public interface ProdutoRepository {

    void cadastrar(Produto produto);

    List<Produto> listarTodos();

    Optional<Produto> buscarPorId(Long id);

    List<Produto> buscarPorNome(String nome);

    void atualizar(Produto produto);

    void deletar(Long id);
}
