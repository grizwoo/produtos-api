package br.com.teste.produtos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.teste.produtos.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
