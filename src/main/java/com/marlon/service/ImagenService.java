package com.marlon.service;

import java.util.List;

import com.marlon.dto.SubirImagenProductoPeticion;
import com.marlon.model.Imagen;

public interface ImagenService {
	List<Imagen> listarPorProducto(Integer productoId);
	Imagen obtener1(Integer id);
	Imagen registrar(SubirImagenProductoPeticion peticion);
	Imagen modificar(Imagen imagenEditar);
	void eliminar (Integer id);
}
