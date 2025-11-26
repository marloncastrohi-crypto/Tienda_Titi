package com.marlon.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.marlon.model.Categoria;
import com.marlon.repo.CategoriaRepo;
import com.marlon.service.CategoriaService;

@Service
public class CategoriaServiceImpl implements CategoriaService {
	@Autowired
	private CategoriaRepo repo;
	@Override
	public List<Categoria> listar() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public Categoria obtener1(Integer id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElse(null);
	}

	@Override
	public Categoria registrar(Categoria nuevaCategoria) {
		// TODO Auto-generated method stub
		return repo.save(nuevaCategoria);
	}

	@Override
	public Categoria modificar(Categoria categoriaEditar) {
		// TODO Auto-generated method stub
		return repo.save(categoriaEditar);
	}

	@Override
	public void eliminar(Integer id) {
		Optional<Categoria> categoriaDb = repo.findById(id);
		
		if(categoriaDb.isPresent()) repo.deleteById(id);
		
	}

}
