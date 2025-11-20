package com.taller.gestionNotas.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.taller.gestionNotas.exception.BadRequestException;
import com.taller.gestionNotas.exception.ConflictException;
import com.taller.gestionNotas.exception.NotFoundException;
import com.taller.gestionNotas.model.Profesor;
import com.taller.gestionNotas.repository.ProfesorRepository;

@Service
public class ProfesorService {

    private final ProfesorRepository repo;

    public ProfesorService(ProfesorRepository repo) {
        this.repo = repo;
    }

    public List<Profesor> listar() {
        return repo.findAll();
    }

    public Profesor guardar(Profesor profesor) {

        if (profesor.getNombre() == null || profesor.getNombre().isBlank())
            throw new BadRequestException("El nombre es obligatorio");

        if (profesor.getCorreo() == null || profesor.getCorreo().isBlank())
            throw new BadRequestException("El correo es obligatorio");

        if (!profesor.getCorreo().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"))
            throw new BadRequestException("Correo inválido");

        if (repo.findByCorreo(profesor.getCorreo()).isPresent())
            throw new ConflictException("El correo ya está registrado");

        if (profesor.getContrasena() == null || profesor.getContrasena().isBlank())
            throw new BadRequestException("La contraseña es obligatoria");

        if (profesor.getDepartamento() == null || profesor.getDepartamento().isBlank())
            throw new BadRequestException("El departamento es obligatorio");

        return repo.save(profesor);
    }

    public void eliminar(Long id) {
        if (!repo.existsById(id))
            throw new NotFoundException("Profesor no encontrado");

        repo.deleteById(id);
    }

    public Profesor actualizar(Long id, Profesor data) {
    Profesor existente = repo.findById(id)
            .orElseThrow(() -> new NotFoundException("Profesor no encontrado"));

    existente.setNombre(data.getNombre());
    existente.setCorreo(data.getCorreo());
    existente.setContrasena(data.getContrasena());
    existente.setDepartamento(data.getDepartamento());

    return repo.save(existente);
}

}


