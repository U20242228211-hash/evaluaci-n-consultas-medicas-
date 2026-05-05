package com.usco.evaluacion2.entity;

import java.time.LocalTime;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConsultaMedica {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank
	@Size(max = 40)
	@Column(nullable = false, length = 40)
	private String nombrePaciente;

	@NotBlank
	@Size(max = 100)
	@Column(nullable = false, length = 100)
	private String motivoConsulta;

	@NotNull
	@Column(nullable = false)
	private Integer numeroConsultorio;

	@NotNull
	@DateTimeFormat(pattern = "HH:mm")
	@Column(nullable = false)
	private LocalTime horaInicio;

	@NotNull
	@DateTimeFormat(pattern = "HH:mm")
	@Column(nullable = false)
	private LocalTime horaFinalizacion;

	@NotNull
	@ManyToOne(optional = false)
	@JoinColumn(nullable = false)
	private Medico medico;

	@NotNull
	@ManyToOne(optional = false)
	@JoinColumn(nullable = false)
	private Usuario paciente;
}
