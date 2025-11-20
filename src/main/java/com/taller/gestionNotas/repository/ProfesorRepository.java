package com.taller.gestionNotas.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taller.gestionNotas.model.Profesor;

public interface ProfesorRepository extends JpaRepository<Profesor, Long> {
    Optional<Profesor> findByCorreo(String correo);
    Optional<Profesor> findByNombre(String nombre);
}

