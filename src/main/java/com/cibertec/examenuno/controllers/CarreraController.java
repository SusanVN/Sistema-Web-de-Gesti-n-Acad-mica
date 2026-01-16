package com.cibertec.examenuno.controllers;

import com.cibertec.examenuno.services.CarreraService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/carrera")
public class CarreraController {

    public CarreraService carreraService;


    public CarreraController(CarreraService carreraService) {
        this.carreraService = carreraService;
    }



    /*@GetMapping("/listar")
    public String listar(@RequestParam(required = false) String keyword, Model model) {
        //keyword -> Tipo String (nulo, vacio, string)
        if (keyword != null && !keyword.isEmpty()) {
            //Filtrar por carrera

            //1. Filtrar por BD

            model.addAttribute("carreras", carreraService.findByCarrera(keyword));
            System.out.println(carreraService.findByCarrera(keyword));

        } else {
            model.addAttribute("carreras", carreraService.findAll());
        }
        model.addAttribute("keyword", keyword);
        return "cursos/curso_listar";
    }*/
}
