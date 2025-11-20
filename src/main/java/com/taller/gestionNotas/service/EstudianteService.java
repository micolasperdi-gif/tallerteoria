package com.taller.gestionNotas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.taller.gestionNotas.exception.BadRequestException;
import com.taller.gestionNotas.exception.ConflictException;
import com.taller.gestionNotas.exception.NotFoundException;
import com.taller.gestionNotas.model.Estudiante;
import com.taller.gestionNotas.repository.EstudianteRepository;

@Service
public class EstudianteService {

    private final EstudianteRepository repo;

    public EstudianteService(EstudianteRepository repo) {
        this.repo = repo;
    }

    public List<Estudiante> listar() {
        return repo.findAll();
    }

    public Estudiante guardar(Estudiante e) {

        if (e.getNombre() == null || e.getNombre().isBlank())
            throw new BadRequestException("El nombre es obligatorio");

        if (e.getCorreo() == null || e.getCorreo().isBlank())
            throw new BadRequestException("El correo es obligatorio");

        if (!isValidEmail(e.getCorreo()))
            throw new BadRequestException("Formato de correo inválido");

        if (e.getContrasena() == null || e.getContrasena().isBlank())
            throw new BadRequestException("La contraseña es obligatoria");

        if (e.getCodigo() == null || e.getCodigo().isBlank())
            throw new BadRequestException("El código es obligatorio");

        if (repo.findByCorreo(e.getCorreo()).isPresent())
            throw new ConflictException("Correo ya registrado");

        if (repo.findByCodigo(e.getCodigo()).isPresent())
            throw new ConflictException("Código ya registrado");

        return repo.save(e);
    }

    public Estudiante actualizar(Long id, Estudiante data) {
        Estudiante existente = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Estudiante no encontrado"));

        existente.setNombre(data.getNombre());
        existente.setCorreo(data.getCorreo());
        existente.setContrasena(data.getContrasena());
        existente.setCodigo(data.getCodigo());

        return repo.save(existente);
    }

    public void eliminar(Long id) {
        if (!repo.existsById(id))
            throw new NotFoundException("Estudiante no existe");

        repo.deleteById(id);
    }

    private boolean isValidEmail(String email) {
        String re = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        return email.matches(re);
    }

    public Optional<Estudiante> buscarPorNombre(String nombre) {
        return repo.findByNombre(nombre);
    }
}
