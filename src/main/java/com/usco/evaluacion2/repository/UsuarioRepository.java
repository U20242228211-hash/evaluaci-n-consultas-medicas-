package com.usco.evaluacion2.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.usco.evaluacion2.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

	boolean existsByUsername(String username);

	Optional<Usuario> findByUsername(String username);
}
