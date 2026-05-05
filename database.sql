CREATE DATABASE IF NOT EXISTS plantilla_parcial_web;
USE plantilla_parcial_web;

-- Las tablas se generan automaticamente con JPA usando spring.jpa.hibernate.ddl-auto=update.
-- Este archivo es una guia de referencia para la base de datos del parcial.
-- Las contrasenas de los usuarios se crean cifradas con BCrypt desde DataInitializer.

-- Roles de referencia:
-- ROLE_ADMINISTRADOR
-- ROLE_MEDICO
-- ROLE_PACIENTE

-- Usuarios de referencia:
-- admin / admin123 / ROLE_ADMINISTRADOR
-- medico1 / medico123 / ROLE_MEDICO
-- medico2 / medico123 / ROLE_MEDICO
-- paciente1 / paciente123 / ROLE_PACIENTE
-- paciente2 / paciente123 / ROLE_PACIENTE

-- Medicos de referencia:
-- Dr. Carlos Perez / Medicina General / usuario medico1
-- Dra. Ana Gomez / Pediatria / usuario medico2

-- Consultas de referencia:
-- Juan Torres / Dolor de cabeza / Consultorio 101 / 08:00-08:30 / Dr. Carlos Perez / paciente1
-- Laura Rojas / Control general / Consultorio 202 / 09:00-09:30 / Dra. Ana Gomez / paciente2
-- Juan Torres / Revision de resultados / Consultorio 101 / 10:00-10:30 / Dr. Carlos Perez / paciente1
