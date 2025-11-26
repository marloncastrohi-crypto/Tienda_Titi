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

import com.marlon.model.Proveedor;
import com.marlon.service.ProveedorService;

@RestController
@RequestMapping ("/provedores")
public class ProveedorController {
	@Autowired
	private ProveedorService service;
	
	@GetMapping
	public List<Proveedor> listar(){
		return service.listar();
	}
	@GetMapping("/{id}")
	public Proveedor obtener1(@PathVariable("id") Integer id) {
		return service.obtener1(id);
	}
	@PostMapping
    public void registrar(@RequestBody Proveedor nuevo){
        service.registrar(nuevo);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable("id") Integer id){
        Proveedor proveedorEncontrado=service.obtener1(id);
        if (proveedorEncontrado != null){
            service.eliminar(id);
        }
    }

    @PutMapping
    public Proveedor actualizar(@RequestBody Proveedor actualizado){

        Proveedor proveedorEncontrado=service.obtener1(actualizado.getId());
        if (proveedorEncontrado != null){
            return service.modificar(actualizado);
        }
        return null;
    }

}
