package com.marlon.service;

import java.util.List;

import com.marlon.model.Proveedor;

public interface ProveedorService {
	List<Proveedor> listar();
	Proveedor obtener1(Integer id);
	Proveedor registrar(Proveedor nuevoProveedor);
	Proveedor modificar(Proveedor proveedorEditar);
	void eliminar (Integer id);

}
