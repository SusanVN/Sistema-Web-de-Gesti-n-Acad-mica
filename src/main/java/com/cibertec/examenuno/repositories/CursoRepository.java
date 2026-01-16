package com.cibertec.examenuno.repositories;

import com.cibertec.examenuno.models.Curso;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CursoRepository extends CrudRepository<Curso, Long> {

    List<Curso> findByCarreraId(Long carreraId);
}
