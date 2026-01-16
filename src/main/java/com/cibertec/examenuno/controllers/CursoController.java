package com.cibertec.examenuno.controllers;

import com.cibertec.examenuno.services.CarreraService;
import com.cibertec.examenuno.services.CursoService;
import jakarta.persistence.Column;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/curso")
public class CursoController {
    private CursoService cursoService;
    private CarreraService carreraService;

    public CursoController(CursoService cursoService, CarreraService carreraService) {
        this.cursoService = cursoService;
        this.carreraService = carreraService;
    }

    @GetMapping("/listar")
    public String listarCursos(


            @RequestParam(required = false) Long carreraId,
            Model model) {

        // Lista de carreras para el combo
        model.addAttribute("carreras", carreraService.findAll());

        // Lista de cursos filtrados o sin filtro
        model.addAttribute("cursos", cursoService.listarPorCarrera(carreraId));

        // Mantener el valor seleccionado en el combo
        model.addAttribute("carreraId", carreraId);

        return "cursos/curso_listar";
    }


}
