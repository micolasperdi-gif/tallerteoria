package com.taller.gestionNotas.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taller.gestionNotas.aspects.RequireRole;
import com.taller.gestionNotas.model.Profesor;
import com.taller.gestionNotas.service.ProfesorService;

@RestController
@RequestMapping("/profesores")
@RequireRole({"Profesor"})
public class ProfesorController {

    private final ProfesorService service;

    public ProfesorController(ProfesorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Profesor> listar() {
        return service.listar();
    }

    @PostMapping
    public Profesor crear(@RequestBody Profesor profesor) {
        return service.guardar(profesor);
    }

    @PutMapping("/{id}")
    public Profesor actualizar(@PathVariable Long id, @RequestBody Profesor profesor) {
        return service.actualizar(id, profesor);
    }

}


