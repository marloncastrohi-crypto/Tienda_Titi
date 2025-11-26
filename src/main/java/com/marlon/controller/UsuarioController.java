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

import com.marlon.model.Usuario;
import com.marlon.service.UsuarioService;

@RestController
@RequestMapping ("/usuarios")
public class UsuarioController {
	@Autowired
	private UsuarioService service;
	
	@GetMapping
	public List<Usuario> listar(){
		return service.listar();
	}
	@GetMapping("/{id}")
	public Usuario obtener1(@PathVariable("id") Integer id) {
		return service.obtener1(id);
	}
	@PostMapping
    public void registrar(@RequestBody Usuario nuevo){
        service.registrar(nuevo);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable("id") Integer id){
        Usuario usuarioEncontrado=service.obtener1(id);
        if (usuarioEncontrado != null){
            service.eliminar(id);
        }
    }

    @PutMapping
    public Usuario actualizar(@RequestBody Usuario actualizado){

        Usuario usuarioEncontrado=service.obtener1(actualizado.getId());
        if (usuarioEncontrado != null){
            return service.modificar(actualizado);
        }
        return null;
    }

}
