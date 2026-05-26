package com.springsecuritybasico.praticademo.repository;

import com.springsecuritybasico.praticademo.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}