package com.taller.gestionNotas.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.taller.gestionNotas.exception.BadRequestException;
import com.taller.gestionNotas.exception.ConflictException;
import com.taller.gestionNotas.exception.NotFoundException;
import com.taller.gestionNotas.model.Materia;
import com.taller.gestionNotas.repository.MateriaRepository;

@Service
public class MateriaService {

    private final MateriaRepository repo;

    public MateriaService(MateriaRepository repo) {
        this.repo = repo;
    }

    public List<Materia> listar() {
        return repo.findAll();
    }

    public Materia guardar(Materia materia) {

        if (materia.getNombre() == null || materia.getNombre().isBlank())
            throw new BadRequestException("El nombre de la materia es obligatorio");

        if (materia.getCreditos() == null || materia.getCreditos() < 1)
            throw new BadRequestException("Los créditos deben ser al menos 1");

        if (repo.findByNombre(materia.getNombre()).isPresent())
            throw new ConflictException("Esta materia ya existe");

        return repo.save(materia);
    }

    public void eliminar(Long id) {
        if (!repo.existsById(id))
            throw new NotFoundException("Materia no encontrada");

        repo.deleteById(id);
    }

    public Materia actualizar(Long id, Materia data) {
    Materia existente = repo.findById(id)
            .orElseThrow(() -> new NotFoundException("Materia no encontrada"));

    existente.setNombre(data.getNombre());
    existente.setCreditos(data.getCreditos());

    return repo.save(existente);
}

}


