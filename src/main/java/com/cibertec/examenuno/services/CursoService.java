package com.cibertec.examenuno.services;

import com.cibertec.examenuno.models.Alumno;
import com.cibertec.examenuno.models.Curso;
import com.cibertec.examenuno.repositories.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    public Iterable<Curso> listarTodos() {
        return cursoRepository.findAll();
    }

    public Iterable<Curso> listarPorCarrera(Long carreraId) {
        if (carreraId == null) {
            return cursoRepository.findAll();
        }
        return cursoRepository.findByCarreraId(carreraId);
    }
}
