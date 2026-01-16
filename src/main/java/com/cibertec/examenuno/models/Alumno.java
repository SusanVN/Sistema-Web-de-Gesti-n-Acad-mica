package com.cibertec.examenuno.models;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity(name= "AlumnosTabla") //hacer sql dentro del codigo java
@Table(name="Alumnos")//base de datos
public class Alumno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name= "Nombre")
    private String nombre;

    @Column (name= "Apellido")
    private String apellido;

    @ManyToOne   //crea la columna para la llave foranea
    @JoinColumn(name="carrera_id") //nombre personalizado a la columna de interrelacion
    private Carrera carrera;

    @Column(name = "Codigo_estudiante")
    private Long codigoEstudiante;

    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;

    public Alumno() {
    }

    public Alumno(Long id, String nombre, String apellido, Carrera carrera, Long codigoEstudiante, LocalDate fechaNacimiento) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.carrera = carrera;
        this.codigoEstudiante = codigoEstudiante;
        this.fechaNacimiento = fechaNacimiento;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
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

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Carrera getCarrera() {
        return carrera;
    }

    public void setCarrera(Carrera carrera) {
        this.carrera = carrera;
    }

    public Long getCodigoEstudiante() {
        return codigoEstudiante;
    }

    public void setCodigoEstudiante(Long codigoEstudiante) {
        this.codigoEstudiante = codigoEstudiante;
    }
}
