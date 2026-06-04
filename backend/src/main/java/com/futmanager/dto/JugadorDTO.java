package com.futmanager.dto;

public class JugadorDTO {
    private Long id;
    private String nombre;
    private String posicion;
    private String nacionalidad;
    private Long equipoId;
    private String equipoNombre;

    public JugadorDTO() {
    }

    public JugadorDTO(Long id, String nombre, String posicion, String nacionalidad, Long equipoId,
            String equipoNombre) {
        this.id = id;
        this.nombre = nombre;
        this.posicion = posicion;
        this.nacionalidad = nacionalidad;
        this.equipoId = equipoId;
        this.equipoNombre = equipoNombre;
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

    public String getPosicion() {
        return posicion;
    }

    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public Long getEquipoId() {
        return equipoId;
    }

    public void setEquipoId(Long equipoId) {
        this.equipoId = equipoId;
    }

    public String getEquipoNombre() {
        return equipoNombre;
    }

    public void setEquipoNombre(String equipoNombre) {
        this.equipoNombre = equipoNombre;
    }
}
