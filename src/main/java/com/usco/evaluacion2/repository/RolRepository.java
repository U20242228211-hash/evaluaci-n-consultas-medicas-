package com.usco.evaluacion2.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.usco.evaluacion2.entity.Rol;

public interface RolRepository extends JpaRepository<Rol, Long> {

	boolean existsByNombre(String nombre);

	Optional<Rol> findByNombre(String nombre);
}
