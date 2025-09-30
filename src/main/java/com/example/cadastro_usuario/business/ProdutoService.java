package com.example.cadastro_usuario.business;

import com.example.cadastro_usuario.infrastructure.entitys.Produto;
import com.example.cadastro_usuario.infrastructure.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

@Service

public class ProdutoService {

    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public void salvarProduto(Produto produto){
        repository.saveAndFlush(produto);
    }

    public Produto buscarProdutoPorNome(String nome){
        return repository.findByNome(nome).orElseThrow(
                () -> new RuntimeException("Produto não encontrado")
        );

    }

    public void deletarProdutoPorNome(String nome){
        repository.deleteByNome(nome);
    }

    public void atualizarProdutoPorId(Integer id, Produto produto){
        Produto produtoEntity = repository.findById(id).orElseThrow(() ->
            new RuntimeException("Produto não encontrado"));
        Produto produtoAtualizado = Produto.builder()
                .nome(produto.getNome() != null ? produto.getNome() :
                        produtoEntity.getNome())
                .descricao(produto.getDescricao() != null ? produto.getDescricao() :
                        produtoEntity.getDescricao())
                .preco(produto.getPreco() != null ? produto.getPreco() :
                        produtoEntity.getPreco())
                .categoria(produto.getCategoria() != null ? produto.getCategoria() :
                        produtoEntity.getCategoria())
                .id(produtoEntity.getId())
                .build();

        repository.saveAndFlush(produtoAtualizado);

    }

    public java.util.List<Produto> listarTodosProdutos(){
        return repository.findAll();
    }



}
