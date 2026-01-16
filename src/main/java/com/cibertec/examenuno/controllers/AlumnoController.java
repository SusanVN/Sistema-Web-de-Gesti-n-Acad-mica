package com.cibertec.examenuno.controllers;

import com.cibertec.examenuno.models.Alumno;
import com.cibertec.examenuno.services.AlumnoService;
import com.cibertec.examenuno.services.CarreraService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/")
public class AlumnoController {

    private AlumnoService alumnoService;
    private CarreraService carreraService;

    public AlumnoController(AlumnoService alumnoService, CarreraService carreraService) {
        this.alumnoService = alumnoService;
        this.carreraService = carreraService;
    }

    @GetMapping("/alumnos")
    public String getAllAlumnos(Model model){
        model.addAttribute("alumnos",alumnoService.findAll());
        return "alumnos/alumnos";
    }

    @GetMapping("/nuevo")
    public String nuevoAlumno(Model model){  //mandando info del nuevo alumno desde la vista
        model.addAttribute("alumno", new Alumno());
        model.addAttribute("carreras",carreraService.findAll()); // agregamos la informacion de las carreras
        return "alumnos/alumno_nuevo";
    }

    @PostMapping("/save")
    public String guardarAlumno(@ModelAttribute Alumno alumno, Model model) {
        try {
            alumnoService.save(alumno);
            model.addAttribute("mensajeExito", "Alumno registrado correctamente.");
            model.addAttribute("alumno", new Alumno()); // Resetea el formulario
        } catch (Exception e) {
            model.addAttribute("mensajeError", "Hubo un error al registrar el alumno: " + e.getMessage());
            model.addAttribute("alumno", alumno); // Mantiene los datos ingresados
        }

        model.addAttribute("carreras", carreraService.findAll());
        return "alumnos/alumno_nuevo"; // Regresa a la misma vista
    }


}
