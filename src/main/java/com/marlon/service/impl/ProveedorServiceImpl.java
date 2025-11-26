package com.marlon.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.marlon.model.Proveedor;
import com.marlon.repo.ProveedorRepo;
import com.marlon.service.ProveedorService;

@Service
public class ProveedorServiceImpl implements ProveedorService {
	@Autowired
	private ProveedorRepo repo;
	@Override
	public List<Proveedor> listar() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public Proveedor obtener1(Integer id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElse(null);
	}

	@Override
	public Proveedor registrar(Proveedor nuevoProveedor) {
		// TODO Auto-generated method stub
		return repo.save(nuevoProveedor);
	}

	@Override
	public Proveedor modificar(Proveedor ProveedorEditar) {
		// TODO Auto-generated method stub
		return repo.save(ProveedorEditar);
	}

	@Override
	public void eliminar(Integer id) {
		// TODO Auto-generated method stub
		Optional<Proveedor> Proveedordb= repo.findById(id);
		if(Proveedordb.isPresent()) repo.deleteById(id);
		
	}

}
