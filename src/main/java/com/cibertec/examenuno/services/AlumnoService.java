package com.cibertec.examenuno.services;

import com.cibertec.examenuno.models.Alumno;
import com.cibertec.examenuno.repositories.AlumnoRepository;
import org.springframework.stereotype.Service;

@Service
public class AlumnoService {

    private AlumnoRepository alumnoRepository;

    public AlumnoService(AlumnoRepository alumnoRepository) {
        this.alumnoRepository = alumnoRepository;
    }

    public Iterable<Alumno> findAll(){
        return alumnoRepository.findAll();
    }

    public Alumno save(Alumno alumno){
        return alumnoRepository.save(alumno);
    }

}
