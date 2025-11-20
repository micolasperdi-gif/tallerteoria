package com.taller.gestionNotas.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.taller.gestionNotas.exception.BadRequestException;
import com.taller.gestionNotas.exception.NotFoundException;
import com.taller.gestionNotas.model.Estudiante;
import com.taller.gestionNotas.model.Materia;
import com.taller.gestionNotas.model.Nota;
import com.taller.gestionNotas.repository.EstudianteRepository;
import com.taller.gestionNotas.repository.MateriaRepository;
import com.taller.gestionNotas.repository.NotaRepository;

@Service
public class NotaService {

    private final NotaRepository repo;
    private final EstudianteRepository eRepo;
    private final MateriaRepository mRepo;

    public NotaService(NotaRepository repo, EstudianteRepository eRepo, MateriaRepository mRepo) {
        this.repo = repo;
        this.eRepo = eRepo;
        this.mRepo = mRepo;
    }

    public Nota guardar(Nota nota) {

        if (nota.getValor() == null || nota.getValor() < 0.0 || nota.getValor() > 5.0)
            throw new BadRequestException("El valor debe estar entre 0.0 y 5.0");

        if (nota.getPorcentaje() == null || nota.getPorcentaje() < 1 || nota.getPorcentaje() > 100)
            throw new BadRequestException("El porcentaje debe estar entre 1 y 100");

        Estudiante estudiante = eRepo.findById(nota.getEstudiante().getId())
                .orElseThrow(() -> new NotFoundException("Estudiante no encontrado"));

        Materia materia = mRepo.findById(nota.getMateria().getId())
                .orElseThrow(() -> new NotFoundException("Materia no encontrada"));

        List<Nota> existentes = repo.findByEstudianteId(estudiante.getId());

        int suma = existentes.stream()
                .mapToInt(Nota::getPorcentaje)
                .sum();

        if (suma + nota.getPorcentaje() > 100)
            throw new BadRequestException("La suma de porcentajes supera 100%");

        nota.setEstudiante(estudiante);
        nota.setMateria(materia);

        return repo.save(nota);
    }

    public List<Nota> listarPorEstudiante(Long id) {
        return repo.findByEstudianteId(id);
    }

    public double promedio(Long estudianteId) {

        double prom = repo.findByEstudianteId(estudianteId)
                .stream()
                .mapToDouble(n -> n.getValor() * (n.getPorcentaje() / 100.0))
                .sum();

        return Math.round(prom * 100.0) / 100.0;
    }

    public Nota actualizar(Long id, Nota data) {

    Nota existente = repo.findById(id)
            .orElseThrow(() -> new NotFoundException("Nota no encontrada"));

    if (data.getValor() == null || data.getValor() < 0.0 || data.getValor() > 5.0)
        throw new BadRequestException("El valor debe estar entre 0.0 y 5.0");

    if (data.getPorcentaje() == null || data.getPorcentaje() < 1 || data.getPorcentaje() > 100)
        throw new BadRequestException("El porcentaje debe estar entre 1 y 100");

    Estudiante est = eRepo.findById(data.getEstudiante().getId())
            .orElseThrow(() -> new NotFoundException("Estudiante no encontrado"));

    Materia mat = mRepo.findById(data.getMateria().getId())
            .orElseThrow(() -> new NotFoundException("Materia no encontrada"));

    int suma = repo.findByEstudianteId(est.getId())
            .stream()
            .filter(n -> !n.getId().equals(id))
            .mapToInt(Nota::getPorcentaje)
            .sum();

    if (suma + data.getPorcentaje() > 100)
        throw new BadRequestException("La suma de porcentajes supera 100%");

    existente.setValor(data.getValor());
    existente.setPorcentaje(data.getPorcentaje());
    existente.setDescripcion(data.getDescripcion());
    existente.setEstudiante(est);
    existente.setMateria(mat);

    return repo.save(existente);
}

    public void eliminar(Long id) {
    if (!repo.existsById(id))
        throw new NotFoundException("Nota no encontrada");

    repo.deleteById(id);
}


}


