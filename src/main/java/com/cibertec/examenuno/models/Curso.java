package com.cibertec.examenuno.models;

import jakarta.persistence.*;

@Entity//hacer sql dentro del codigo java
@Table(name="Cursos")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column (name= "Nombre_Curso")
    private String nombreCurso;

    private int ciclo;
    private String nombreDocente;

    @ManyToOne
    @JoinColumn(name="carrera_id")
    private Carrera carrera;


    public Curso() {
    }

    public Curso(Long id, String nombreCurso, int ciclo, String nombreDocente, Carrera carrera) {
        this.id = id;
        this.nombreCurso = nombreCurso;
        this.ciclo = ciclo;
        this.nombreDocente = nombreDocente;
        this.carrera = carrera;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreCurso() {
        return nombreCurso;
    }

    public void setNombreCurso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    public int getCiclo() {
        return ciclo;
    }

    public void setCiclo(int ciclo) {
        this.ciclo = ciclo;
    }

    public String getNombreDocente() {
        return nombreDocente;
    }

    public void setNombreDocente(String nombreDocente) {
        this.nombreDocente = nombreDocente;
    }

    public Carrera getCarrera() {
        return carrera;
    }

    public void setCarrera(Carrera carrera) {
        this.carrera = carrera;
    }
}
