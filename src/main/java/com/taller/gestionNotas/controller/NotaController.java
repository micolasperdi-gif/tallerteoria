package com.taller.gestionNotas.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taller.gestionNotas.aspects.RequireRole;
import com.taller.gestionNotas.model.Nota;
import com.taller.gestionNotas.service.NotaService;

@RestController
@RequestMapping("/notas")
public class NotaController {

    private final NotaService service;

    public NotaController(NotaService service) {
        this.service = service;
    }

    @RequireRole({"Profesor"})
    @PostMapping
    public Nota crear(@RequestBody Nota nota) {
        return service.guardar(nota);
    }

    @RequireRole({"Profesor", "Alumno"})
    @GetMapping("/estudiante/{id}")
    public Object listar(@PathVariable Long id) {
        return service.listarPorEstudiante(id);
    }

    @RequireRole({"Profesor", "Alumno"})
    @GetMapping("/promedio/{id}")
    public Object promedio(@PathVariable Long id) {
        return service.promedio(id);
    }

    @RequireRole({"Profesor"})
    @PutMapping("/{id}")
    public Nota actualizar(@PathVariable Long id, @RequestBody Nota nota) {
        return service.actualizar(id, nota);
    }

    @RequireRole({"Profesor"})
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "Nota eliminada";
    }



}


