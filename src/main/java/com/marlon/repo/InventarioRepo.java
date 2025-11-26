package com.marlon.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.marlon.model.Inventario;

public interface InventarioRepo extends JpaRepository<Inventario, Integer> {

}
