package com.taller.gestionNotas.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taller.gestionNotas.model.Estudiante;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    Optional<Estudiante> findByCorreo(String correo);
    Optional<Estudiante> findByCodigo(String codigo);
    Optional<Estudiante> findByNombre(String nombre);
}

