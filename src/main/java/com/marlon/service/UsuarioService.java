package com.marlon.service;

import java.util.List;

import com.marlon.model.Usuario;

public interface UsuarioService {
	List<Usuario> listar();
	Usuario obtener1(Integer id);
	Usuario registrar(Usuario nuevoUsuario);
	Usuario modificar(Usuario usuarioEditar);
	void eliminar (Integer id);

}
