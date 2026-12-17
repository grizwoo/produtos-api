package br.com.teste.produtos.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.teste.produtos.dto.ProdutoRequest;
import br.com.teste.produtos.model.Produto;
import br.com.teste.produtos.repository.ProdutoRepository;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public Produto cadastrar(ProdutoRequest dados) {
        Produto produto = new Produto();
        copiar(dados, produto);
        return repository.save(produto);
    }

    public List<Produto> listar() {
        return repository.findAll();
    }

    public Optional<Produto> buscar(Long codigo) {
        return repository.findById(codigo);
    }

    @Transactional
    public Optional<Produto> alterar(Long codigo, ProdutoRequest dados) {
        return repository.findById(codigo).map(produto -> {
            copiar(dados, produto);
            return produto;
        });
    }

    @Transactional
    public boolean excluir(Long codigo) {
        if (!repository.existsById(codigo)) {
            return false;
        }
        repository.deleteById(codigo);
        return true;
    }

    private void copiar(ProdutoRequest dados, Produto produto) {
        produto.setNome(dados.nome());
        produto.setPreco(dados.preco());
        produto.setMarca(dados.marca());
    }
}
