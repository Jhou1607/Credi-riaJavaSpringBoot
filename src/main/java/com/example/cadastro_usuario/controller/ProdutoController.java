package com.example.cadastro_usuario.controller;

import com.example.cadastro_usuario.business.ProdutoService;
import com.example.cadastro_usuario.infrastructure.entitys.Produto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/produto")
@RequiredArgsConstructor

public class ProdutoController {
    private final ProdutoService produtoService;

    @PostMapping
    public ResponseEntity<Void> salvarProduto(@RequestBody Produto produto) {
        produtoService.salvarProduto(produto);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Produto> buscarProdutoPorNome(@RequestParam String nome) {
        return ResponseEntity.ok(produtoService.buscarProdutoPorNome(nome));
    }

    @GetMapping("/todos")
    public ResponseEntity<java.util.List<Produto>> listarTodosProdutos() {
        try {
            java.util.List<Produto> produtos = produtoService.listarTodosProdutos();
            return ResponseEntity.ok(produtos);
        } catch (Exception e) {
            System.err.println("Erro ao listar produtos: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    @DeleteMapping
    public ResponseEntity<Void> deletarProdutoPorNome(@RequestParam String nome){
        produtoService.deletarProdutoPorNome(nome);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> atualizarProdutoPorId(@RequestBody Produto produto, @RequestParam Integer id){
        produtoService.atualizarProdutoPorId(id, produto);
        return ResponseEntity.ok().build();
    }

}
