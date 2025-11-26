package com.marlon.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.marlon.model.Categoria;

public interface CategoriaRepo extends JpaRepository<Categoria, Integer>{

}
