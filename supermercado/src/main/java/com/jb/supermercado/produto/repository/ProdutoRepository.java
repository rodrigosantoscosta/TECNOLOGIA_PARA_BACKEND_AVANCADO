package com.jb.supermercado.produto.repository;


import com.jb.supermercado.produto.entity.ProdutoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<ProdutoEntity, Long> {
    boolean existsByNome(String nome);
}
