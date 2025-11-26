package com.marlon.service;

import java.util.List;

import com.marlon.model.Producto;

public interface ProductoService {
	List<Producto> listar();
	Producto obtener1(Integer id);
	Producto registrar(Producto nuevoProducto);
	Producto modificar(Producto productoEditar);
	void eliminar (Integer id);

}
