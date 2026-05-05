package com.usco.evaluacion2.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.usco.evaluacion2.entity.ConsultaMedica;

public interface ConsultaMedicaRepository extends JpaRepository<ConsultaMedica, Long> {

	List<ConsultaMedica> findByMedicoUsuarioUsername(String username);

	List<ConsultaMedica> findByPacienteUsername(String username);

	Optional<ConsultaMedica> findByIdAndPacienteUsername(Long id, String username);

	Optional<ConsultaMedica> findByIdAndMedicoUsuarioUsername(Long id, String username);
}
