package com.cibertec.examenuno.models;

import jakarta.persistence.*;

@Entity //hacer sql dentro del codigo java
@Table(name="Carreras")//base de datos
public class Carrera {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    @Column (name= "Nombre_Carrera")
    private String nombreCarrera;

    @Column (name= "Facultad")
    private String facultad;

    public Carrera() {
    }

    public Carrera(Long id, String nombreCarrera, String facultad) {
        this.id = id;
        this.nombreCarrera = nombreCarrera;
        this.facultad = facultad;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreCarrera() {
        return nombreCarrera;
    }

    public void setNombreCarrera(String nombreCarrera) {
        this.nombreCarrera = nombreCarrera;
    }

    public String getFacultad() {
        return facultad;
    }

    public void setFacultad(String facultad) {
        this.facultad = facultad;
    }
}
