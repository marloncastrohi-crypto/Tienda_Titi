package com.marlon.service;

import java.util.List;

import com.marlon.model.Inventario;

public interface InventarioService {
	List<Inventario> listar();
	Inventario obtener1(Integer id);
	Inventario registrar(Inventario nuevoInventario);
	Inventario modificar(Inventario inventarioEditar);
	void eliminar (Integer id);

}
