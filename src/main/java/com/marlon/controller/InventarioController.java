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

import com.marlon.model.Inventario;
import com.marlon.service.InventarioService;

@RestController
@RequestMapping ("/inventarios")
public class InventarioController {
	@Autowired
	private InventarioService service;
	
	@GetMapping
	public List<Inventario> listar(){
		return service.listar();
	}
	@GetMapping("/{id}")
	public Inventario obtener1(@PathVariable("id") Integer id) {
		return service.obtener1(id);
	}
	@PostMapping
    public void registrar(@RequestBody Inventario nuevo){
        service.registrar(nuevo);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable("id") Integer id){
        Inventario inventarioEncontrado=service.obtener1(id);
        if (inventarioEncontrado != null){
            service.eliminar(id);
        }
    }

    @PutMapping
    public Inventario actualizar(@RequestBody Inventario actualizado){

        Inventario inventarioEncontrado=service.obtener1(actualizado.getId());
        if (inventarioEncontrado != null){
            return service.modificar(actualizado);
        }
        return null;
    }

}
