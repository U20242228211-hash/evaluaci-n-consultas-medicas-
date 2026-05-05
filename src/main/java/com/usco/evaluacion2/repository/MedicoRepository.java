package com.usco.evaluacion2.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.usco.evaluacion2.entity.Medico;

public interface MedicoRepository extends JpaRepository<Medico, Long> {

	boolean existsByNombre(String nombre);

	Optional<Medico> findByNombre(String nombre);
}
