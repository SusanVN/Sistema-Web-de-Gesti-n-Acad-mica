package com.cibertec.examenuno.services;

import com.cibertec.examenuno.models.Carrera;
import com.cibertec.examenuno.models.Curso;
import com.cibertec.examenuno.repositories.CarreraRepository;
import org.springframework.stereotype.Service;

@Service
public class CarreraService {

    private CarreraRepository carreraRepository;

    public CarreraService(CarreraRepository carreraRepository) {
        this.carreraRepository = carreraRepository;
    }

    public Iterable<Carrera> findAll(){
        return carreraRepository.findAll();
    }

    public Iterable<Carrera> findByCarrera(String carrera) {
        return carreraRepository.findByNombreCarreraContainingIgnoreCase(carrera);
    }

}
