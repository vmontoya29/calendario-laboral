package com.calendariolaboral.calendario_laboral.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Pais {
    @Id
    private Integer id;
    private String nombre; // Nombre del país

    // Getters y Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
