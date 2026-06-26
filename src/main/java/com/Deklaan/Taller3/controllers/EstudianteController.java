package com.Deklaan.Taller3.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Deklaan.Taller3.services.EstudianteService;
import com.Deklaan.Taller3.Dtos.EstudiantesDto.EstudianteRequestDto;
import lombok.RequiredArgsConstructor;
import com.Deklaan.Taller3.Dtos.EstudiantesDto.EstudianteResponseDto;
import java.util.List;


@RestController
@RequestMapping("/Estudiante")
@RequiredArgsConstructor


public class EstudianteController {

    //inyectamos el servicio de estudiante para poder utilizar sus metodos y manejar las 
    // solicitudes relacionadas con los estudiantes.
    private final EstudianteService estudianteService;



    //se pone publuic void porque no se espera una respuesta al cliente, 
    // es decir, el cliente solo envia los datos para crear un nuevo estudiante y no se 
    // espera que el servidor devuelva una respuesta con los datos del estudiante creado o 
    // cualquier otra informacion.
    @PostMapping("/crear")//damos una ruta para la creacion
    public void crearEstudiante(@RequestBody EstudianteRequestDto estudianteRequestDto){
        estudianteService.crearEstudiante(estudianteRequestDto);
    }

    @GetMapping("/Listar")
    public List<EstudianteResponseDto> obtenerTodosLosEstudiantes(){
        return estudianteService.obtenerTodosLosEstudiantes();
    }

}
