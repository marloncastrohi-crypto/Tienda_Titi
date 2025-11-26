package com.marlon.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.marlon.model.Usuario;
import com.marlon.repo.UsuarioRepo;
import com.marlon.service.UsuarioService;

@Service
public class UsuarioServiceImpl implements UsuarioService {
	@Autowired
	private UsuarioRepo repo;
	@Override
	public List<Usuario> listar() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public Usuario obtener1(Integer id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElse(null);
	}

	@Override
	public Usuario registrar(Usuario nuevoUsuario) {
		// TODO Auto-generated method stub
		return repo.save(nuevoUsuario);
	}

	@Override
	public Usuario modificar(Usuario UsuarioEditar) {
		// TODO Auto-generated method stub
		return repo.save(UsuarioEditar);
	}

	@Override
	public void eliminar(Integer id) {
		// TODO Auto-generated method stub
		Optional<Usuario> Usuariodb= repo.findById(id);
		if(Usuariodb.isPresent()) repo.deleteById(id);
		
	}

}
