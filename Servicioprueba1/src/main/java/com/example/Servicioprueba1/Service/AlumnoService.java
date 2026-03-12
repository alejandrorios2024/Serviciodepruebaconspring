package com.example.Servicioprueba1.Service;

import com.example.Servicioprueba1.Model.Alumno;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AlumnoService {

    private List<Alumno> alumnos = new ArrayList<>();

    public AlumnoService() {
        alumnos.add(new Alumno(1, "Juan", 20));
        alumnos.add(new Alumno(2, "Maria", 22));
        alumnos.add(new Alumno(3, "Carlos", 19));
    }

    public List<Alumno> obtenerAlumnos() {
        return alumnos;
    }

    public Alumno obtenerAlumnoPorId(int id) {

        for (Alumno alumno : alumnos) {
            if (alumno.getId() == id) {
                return alumno;
            }
        }

        return null;
    }
}