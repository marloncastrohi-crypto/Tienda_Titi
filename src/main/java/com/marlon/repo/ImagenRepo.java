package com.marlon.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.marlon.model.Imagen;

public interface ImagenRepo extends JpaRepository<Imagen,Integer> {
	List<Imagen> findByProductoId(int productoId);
	

}
