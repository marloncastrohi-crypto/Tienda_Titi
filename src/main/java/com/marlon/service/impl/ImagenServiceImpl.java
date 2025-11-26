package com.marlon.service.impl;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.marlon.dto.SubirImagenProductoPeticion;
import com.marlon.model.Imagen;
import com.marlon.model.Producto;
import com.marlon.repo.ImagenRepo;
import com.marlon.repo.ProductoRepo;
import com.marlon.service.ImagenService;
@Service
public class ImagenServiceImpl implements ImagenService {
	@Autowired
	private ImagenRepo repo;
	@Autowired
	private ProductoRepo repoProducto;
	@Autowired
	private LocalStorageService localService;
	@Override
	public List<Imagen> listarPorProducto(Integer productoId) {
		// TODO Auto-generated method stub
		return repo.findByProductoId(productoId);
	}
	
	@Override
	public Imagen obtener1(Integer id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElse(null);
	}

	
	
	@Override
	public void eliminar(Integer id) {
		// TODO Auto-generated method stub
		repo.deleteById(id);
		
	}
	
	@Override
	public Imagen registrar(SubirImagenProductoPeticion peticion) {
		Producto producto= repoProducto.findById(peticion.getProductoId()).orElse(null);
		String imagenUrl;
		try {
			imagenUrl = localService.uploadBase64Image(peticion.getImagenBase64());
			Imagen nuevaImagen= new Imagen();
			nuevaImagen.setProducto(producto);
			nuevaImagen.setUrl(imagenUrl);
			return repo.save(nuevaImagen);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public Imagen modificar(Imagen imagenEditar) {
		// TODO Auto-generated method stub
		return repo.save(imagenEditar);
	}



}
