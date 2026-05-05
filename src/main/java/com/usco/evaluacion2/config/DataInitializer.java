package com.usco.evaluacion2.config;

import java.time.LocalTime;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.usco.evaluacion2.entity.ConsultaMedica;
import com.usco.evaluacion2.entity.Medico;
import com.usco.evaluacion2.entity.Rol;
import com.usco.evaluacion2.entity.Usuario;
import com.usco.evaluacion2.repository.ConsultaMedicaRepository;
import com.usco.evaluacion2.repository.MedicoRepository;
import com.usco.evaluacion2.repository.RolRepository;
import com.usco.evaluacion2.repository.UsuarioRepository;

@Configuration
public class DataInitializer {

	@Bean
	CommandLineRunner initData(RolRepository rolRepository, UsuarioRepository usuarioRepository,
			MedicoRepository medicoRepository, ConsultaMedicaRepository consultaMedicaRepository) {
		return args -> {
			BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

			Rol rolAdministrador = crearRolSiNoExiste(rolRepository, "ROLE_ADMINISTRADOR");
			Rol rolMedico = crearRolSiNoExiste(rolRepository, "ROLE_MEDICO");
			Rol rolPaciente = crearRolSiNoExiste(rolRepository, "ROLE_PACIENTE");

			crearUsuarioSiNoExiste(usuarioRepository, passwordEncoder, "admin", "admin123", rolAdministrador);
			Usuario usuarioMedico1 = crearUsuarioSiNoExiste(usuarioRepository, passwordEncoder, "medico1", "medico123",
					rolMedico);
			Usuario usuarioMedico2 = crearUsuarioSiNoExiste(usuarioRepository, passwordEncoder, "medico2", "medico123",
					rolMedico);
			Usuario paciente1 = crearUsuarioSiNoExiste(usuarioRepository, passwordEncoder, "paciente1", "paciente123",
					rolPaciente);
			Usuario paciente2 = crearUsuarioSiNoExiste(usuarioRepository, passwordEncoder, "paciente2", "paciente123",
					rolPaciente);

			Medico medico1 = crearMedicoSiNoExiste(medicoRepository, "Dr. Carlos Perez", "Medicina General",
					usuarioMedico1);
			Medico medico2 = crearMedicoSiNoExiste(medicoRepository, "Dra. Ana Gomez", "Pediatria", usuarioMedico2);

			if (consultaMedicaRepository.count() == 0) {
				crearConsulta(consultaMedicaRepository, "Juan Torres", "Dolor de cabeza", 101, "08:00", "08:30",
						medico1, paciente1);
				crearConsulta(consultaMedicaRepository, "Laura Rojas", "Control general", 202, "09:00", "09:30",
						medico2, paciente2);
				crearConsulta(consultaMedicaRepository, "Juan Torres", "Revision de resultados", 101, "10:00",
						"10:30", medico1, paciente1);
			}
		};
	}

	private Rol crearRolSiNoExiste(RolRepository rolRepository, String nombre) {
		return rolRepository.findByNombre(nombre).orElseGet(() -> {
			Rol rol = new Rol();
			rol.setNombre(nombre);
			return rolRepository.save(rol);
		});
	}

	private Usuario crearUsuarioSiNoExiste(UsuarioRepository usuarioRepository, BCryptPasswordEncoder passwordEncoder,
			String username, String password, Rol rol) {
		return usuarioRepository.findByUsername(username).orElseGet(() -> {
			Usuario usuario = new Usuario();
			usuario.setUsername(username);
			usuario.setPassword(passwordEncoder.encode(password));
			usuario.setEnabled(true);
			usuario.setRol(rol);
			return usuarioRepository.save(usuario);
		});
	}

	private Medico crearMedicoSiNoExiste(MedicoRepository medicoRepository, String nombre, String especialidad,
			Usuario usuario) {
		return medicoRepository.findByNombre(nombre).orElseGet(() -> {
			Medico medico = new Medico();
			medico.setNombre(nombre);
			medico.setEspecialidad(especialidad);
			medico.setUsuario(usuario);
			return medicoRepository.save(medico);
		});
	}

	private void crearConsulta(ConsultaMedicaRepository consultaMedicaRepository, String nombrePaciente,
			String motivoConsulta, Integer numeroConsultorio, String horaInicio, String horaFinalizacion, Medico medico,
			Usuario paciente) {
		ConsultaMedica consulta = new ConsultaMedica();
		consulta.setNombrePaciente(nombrePaciente);
		consulta.setMotivoConsulta(motivoConsulta);
		consulta.setNumeroConsultorio(numeroConsultorio);
		consulta.setHoraInicio(LocalTime.parse(horaInicio));
		consulta.setHoraFinalizacion(LocalTime.parse(horaFinalizacion));
		consulta.setMedico(medico);
		consulta.setPaciente(paciente);
		consultaMedicaRepository.save(consulta);
	}
}
