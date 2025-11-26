package com.marlon.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.marlon.model.Usuario;

public interface UsuarioRepo extends JpaRepository<Usuario, Integer> {

}
