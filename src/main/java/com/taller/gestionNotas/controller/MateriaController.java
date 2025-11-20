package com.taller.gestionNotas.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taller.gestionNotas.aspects.RequireRole;
import com.taller.gestionNotas.model.Materia;
import com.taller.gestionNotas.service.MateriaService;

@RestController
@RequestMapping("/materias")
@RequireRole({"Profesor"})
public class MateriaController {

    private final MateriaService service;

    public MateriaController(MateriaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Materia> listar() {
        return service.listar();
    }

    @PostMapping
    public Materia crear(@RequestBody Materia materia) {
        return service.guardar(materia);
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "Materia eliminada";
    }

    @PutMapping("/{id}")
    public Materia actualizar(@PathVariable Long id, @RequestBody Materia materia) {
        return service.actualizar(id, materia);
    }

}


