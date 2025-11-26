package com.marlon.service.impl;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.marlon.model.Categoria;
import com.marlon.model.Producto;
import com.marlon.model.Proveedor;
import com.marlon.repo.CategoriaRepo;
import com.marlon.repo.ProductoRepo;
import com.marlon.repo.ProveedorRepo;
import com.marlon.service.ProductoService;

@Service
public class ProductoServiceImpl implements ProductoService {
	@Autowired
	private ProductoRepo repo;
	
	@Autowired
	private CategoriaRepo categoriaRepo;

	@Autowired
	private ProveedorRepo proveedorRepo;
	@Override
	public List<Producto> listar() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public Producto obtener1(Integer id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElse(null);
	}

	@Override
	public Producto registrar(Producto nuevoProducto) {
		// TODO Auto-generated method stub
		if (nuevoProducto.getCategorias() != null && !nuevoProducto.getCategorias().isEmpty()) {
            Set<Categoria> categoriasCompletas = new HashSet<>();
            
            for (Categoria cat : nuevoProducto.getCategorias()) {
                Categoria categoriaDB = categoriaRepo.findById(cat.getId())
                    .orElseThrow(() -> new RuntimeException("Categoría no encontrada: " + cat.getId()));
                categoriasCompletas.add(categoriaDB);
            }
            
            nuevoProducto.setCategorias(categoriasCompletas);
        }
		if (nuevoProducto.getProveedor() != null && nuevoProducto.getProveedor().getId() > 0) {
            Proveedor proveedorDB = proveedorRepo.findById(nuevoProducto.getProveedor().getId())
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));
            nuevoProducto.setProveedor(proveedorDB);
        }
		return repo.save(nuevoProducto);
	}

	@Override
	public Producto modificar(Producto ProductoEditar) {
		// TODO Auto-generated method stub
		return repo.save(ProductoEditar);
	}

	@Override
	public void eliminar(Integer id) {
		// TODO Auto-generated method stub
		Optional<Producto> Productodb= repo.findById(id);
		if(Productodb.isPresent()) repo.deleteById(id);
		
	}

}
