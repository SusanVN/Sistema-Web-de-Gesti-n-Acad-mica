package com.cibertec.examenuno.repositories;

import com.cibertec.examenuno.models.Carrera;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarreraRepository extends CrudRepository<Carrera, Long> {

    Iterable<Carrera> findByNombreCarreraContainingIgnoreCase(String nombreCarrera);

    @Query("select c From Carrera c where c.nombreCarrera = :nombreCarrera")
    Iterable<Carrera> busqueda2(String nombreCarrera);
}
