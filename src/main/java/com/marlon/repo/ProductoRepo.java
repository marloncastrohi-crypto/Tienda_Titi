package com.marlon.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.marlon.model.Producto;

public interface ProductoRepo extends JpaRepository<Producto, Integer> {

}
