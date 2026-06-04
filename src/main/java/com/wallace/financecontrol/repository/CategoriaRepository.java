package com.wallace.financecontrol.repository;

import com.wallace.financecontrol.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository
        extends JpaRepository<Categoria, Long> {

}