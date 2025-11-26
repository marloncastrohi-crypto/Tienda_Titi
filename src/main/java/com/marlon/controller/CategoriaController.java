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

import com.marlon.model.Categoria;
import com.marlon.service.CategoriaService;

@RestController
@RequestMapping ("/categorias")
public class CategoriaController {
	@Autowired
	private CategoriaService service;
	
	@GetMapping
	public List<Categoria> listar(){
		return service.listar();
	}
	@GetMapping("/{id}")
	public Categoria obtener1(@PathVariable("id") Integer id) {
		return service.obtener1(id);
	}
	@PostMapping
    public void registrar(@RequestBody Categoria nuevo){
        service.registrar(nuevo);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable("id") Integer id){
        Categoria categoriaEncontrada=service.obtener1(id);
        if (categoriaEncontrada != null){
            service.eliminar(id);
        }
    }

    @PutMapping
    public Categoria actualizar(@RequestBody Categoria actualizado){

        Categoria categoriaEncontrada=service.obtener1(actualizado.getId());
        if (categoriaEncontrada != null){
            return service.modificar(actualizado);
        }
        return null;
    }
}
