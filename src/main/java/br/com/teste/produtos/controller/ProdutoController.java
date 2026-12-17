package br.com.teste.produtos.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import br.com.teste.produtos.dto.ProdutoRequest;
import br.com.teste.produtos.model.Produto;
import br.com.teste.produtos.service.ProdutoService;

@RestController
public class ProdutoController {

    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    // 201 se cadastrar; 400 se os dados forem invalidos (@Valid)
    @PostMapping("/produtos")
    public ResponseEntity<Produto> cadastrar(@Valid @RequestBody ProdutoRequest dados) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.cadastrar(dados));
    }

    @GetMapping("/produtos")
    public List<Produto> listar() {
        return service.listar();
    }

    // 200 se encontrar; 404 se nao encontrar
    @GetMapping("/produtos/{codigo}")
    public ResponseEntity<Produto> buscar(@PathVariable("codigo") Long codigo) {
        return service.buscar(codigo)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // 200 se alterar; 400 se os dados forem invalidos ou o produto nao existir
    @PutMapping("/produtos/{codigo}")
    public ResponseEntity<Produto> alterar(@PathVariable("codigo") Long codigo,
            @Valid @RequestBody ProdutoRequest dados) {
        return service.alterar(codigo, dados)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.badRequest().build());
    }

    // O enunciado pede "/produto/{codigo}"; o plural tambem e aceito
    @DeleteMapping({ "/produto/{codigo}", "/produtos/{codigo}" })
    public ResponseEntity<Void> excluir(@PathVariable("codigo") Long codigo) {
        if (service.excluir(codigo)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.badRequest().build();
    }
}
