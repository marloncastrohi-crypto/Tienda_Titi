package com.marlon.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.marlon.dto.ProductoDTO;
import com.marlon.dto.SubirImagenProductoPeticion;
import com.marlon.model.Imagen;
import com.marlon.model.Producto;
import com.marlon.service.ImagenService;
import com.marlon.service.ProductoService;

@RestController
@RequestMapping ("/productos")
public class ProductoController {
	@Autowired
	private ProductoService service;
	
	@Autowired
	private ImagenService imagenService;
	@PostMapping("/imagenes")
    public void subirImagenProductos(
    @RequestBody SubirImagenProductoPeticion request){
        imagenService.registrar(request);
        
    }
	@GetMapping
	public List<ProductoDTO> listar(){
		List<ProductoDTO> productos=service.listar().stream().map(
					(producto)->{
						List<Imagen> imagenes=imagenService.listarPorProducto(producto.getId());
						String imagenUrl= imagenes.isEmpty() ? "":imagenes.get(0).getUrl();
						ProductoDTO dto=new ProductoDTO();
						dto.setId(producto.getId());
						dto.setCantidad(producto.getCantidad());
						dto.setNombre(producto.getNombre());
						dto.setDescripcion(producto.getDescripcion());
						dto.setImagen(imagenUrl);
						dto.setPrecio_compra(producto.getPrecio_compra());
						dto.setProveedor(producto.getProveedor());
						dto.setTipo(producto.getTipo());
						dto.setCategorias(producto.getCategorias());
						return dto;
					}
				).toList();
		return productos;
	}
	@GetMapping("/{id}")
	public Producto obtener1(@PathVariable("id") Integer id) {
		return service.obtener1(id);
	}
	@PostMapping
    public Producto registrar(@RequestBody Producto nuevo){
        return service.registrar(nuevo);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable("id") Integer id){
        Producto productoEncontrado=service.obtener1(id);
        if (productoEncontrado != null){
            service.eliminar(id);
        }
    }

    @PutMapping
    public Producto actualizar(@RequestBody Producto actualizado){

        Producto productoEncontrado=service.obtener1(actualizado.getId());
        if (productoEncontrado != null){
            return service.modificar(actualizado);
        }
        return null;
    }

}
