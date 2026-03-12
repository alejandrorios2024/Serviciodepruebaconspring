package com.example.Servicioprueba1.Controller;

import com.example.Servicioprueba1.Model.Alumno;
import com.example.Servicioprueba1.Service.AlumnoService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alumnos")
public class AlumnoController {

    private final AlumnoService alumnoService;

    public AlumnoController(AlumnoService alumnoService) {
        this.alumnoService = alumnoService;
    }

    @GetMapping
    public List<Alumno> obtenerAlumnos() {
        return alumnoService.obtenerAlumnos();
    }

    @GetMapping("/{id}")
    public Alumno obtenerAlumnoPorId(@PathVariable int id) {
        return alumnoService.obtenerAlumnoPorId(id);
    }
} 