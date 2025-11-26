package com.marlon.service;

import java.util.List;

import com.marlon.model.Categoria;

public interface CategoriaService {
	List<Categoria> listar();
	Categoria obtener1(Integer id);
	Categoria registrar(Categoria nuevaCategoria);
	Categoria modificar(Categoria categoriaEditar);
	void eliminar (Integer id);
}
