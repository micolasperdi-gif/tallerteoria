package com.taller.gestionNotas.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@DiscriminatorValue("Alumno")
@Getter @Setter
@NoArgsConstructor
public class Estudiante extends Usuario {

    @Column(unique = true, nullable = false)
    private String codigo;

    @OneToMany(mappedBy = "estudiante", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Nota> notas = new ArrayList<>();

    public Estudiante(String nombre, String correo, String contrasena, String codigo) {
        super(nombre, correo, contrasena);
        this.codigo = codigo;
    }

    public void agregarNota(Nota nota) {
        notas.add(nota);
        nota.setEstudiante(this);
    }
}
