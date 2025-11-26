package com.marlon.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.marlon.model.Inventario;
import com.marlon.repo.InventarioRepo;
import com.marlon.service.InventarioService;

@Service
public class InventarioServiceImpl implements InventarioService {
	@Autowired
	private InventarioRepo repo;
	@Override
	public List<Inventario> listar() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public Inventario obtener1(Integer id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElse(null);
	}

	@Override
	public Inventario registrar(Inventario nuevoInventario) {
		// TODO Auto-generated method stub
		return repo.save(nuevoInventario);
	}

	@Override
	public Inventario modificar(Inventario inventarioEditar) {
		// TODO Auto-generated method stub
		return repo.save(inventarioEditar);
	}

	@Override
	public void eliminar(Integer id) {
		// TODO Auto-generated method stub
		Optional<Inventario> inventariodb= repo.findById(id);
		if(inventariodb.isPresent()) repo.deleteById(id);
		
	}
	

}
