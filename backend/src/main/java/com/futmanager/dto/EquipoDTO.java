package com.futmanager.dto;

public class EquipoDTO {
    private Long id;
    private String nombre;
    private String liga;

    public EquipoDTO() {
    }

    public EquipoDTO(Long id, String nombre, String liga) {
        this.id = id;
        this.nombre = nombre;
        this.liga = liga;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLiga() {
        return liga;
    }

    public void setLiga(String liga) {
        this.liga = liga;
    }
}
