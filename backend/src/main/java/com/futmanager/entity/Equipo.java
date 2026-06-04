package com.futmanager.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "equipos")
public class Equipo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nombre;

    @Column(nullable = false)
    private String liga;

    // Constructors, Getters/Setters

    public Equipo() {}

    public Equipo(String nombre, String liga) {
        this.nombre = nombre;
        this.liga = liga;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getLiga() { return liga; }
    public void setLiga(String liga) { this.liga = liga; }
}
