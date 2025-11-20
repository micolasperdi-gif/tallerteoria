package com.taller.gestionNotas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taller.gestionNotas.model.Nota;

public interface NotaRepository extends JpaRepository<Nota, Long> {

    List<Nota> findByEstudianteId(Long estudianteId);

    List<Nota> findByMateriaId(Long materiaId);
}

