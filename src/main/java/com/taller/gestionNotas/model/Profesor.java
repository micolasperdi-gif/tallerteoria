package com.taller.gestionNotas.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@DiscriminatorValue("Profesor")
@Getter @Setter
@NoArgsConstructor
public class Profesor extends Usuario {

    private String departamento;

    public Profesor(String nombre, String correo, String contrasena, String departamento) {
        super(nombre, correo, contrasena);
        this.departamento = departamento;
    }
}

