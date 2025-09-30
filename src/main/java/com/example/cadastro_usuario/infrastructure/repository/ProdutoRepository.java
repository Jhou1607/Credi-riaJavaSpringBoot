package com.example.cadastro_usuario.infrastructure.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.cadastro_usuario.infrastructure.entitys.Produto;

import java.util.Optional;

public interface ProdutoRepository extends JpaRepository<Produto, Integer> {
    Optional<Produto> findByNome(String nome);

    @Transactional
    void deleteByNome(String nome);
}
