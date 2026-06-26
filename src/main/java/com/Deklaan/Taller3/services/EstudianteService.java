package com.Deklaan.Taller3.services;

import org.springframework.stereotype.Service;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import com.Deklaan.Taller3.repositorys.EstudianteRepository;
import com.Deklaan.Taller3.Dtos.EstudiantesDto.EstudianteRequestDto;
import com.Deklaan.Taller3.Dtos.EstudiantesDto.EstudianteResponseDto;
import com.Deklaan.Taller3.entities.Estudiante;
import java.util.List;
import java.util.ArrayList;


@Data
@RequiredArgsConstructor
@Service
public class EstudianteService {
    
    //inyectamos el repositorio de estudiante para poder realizar operaciones en 
    // la base de datos relacionadas con los estudiantes.
    private final EstudianteRepository estudianteRepository;


    //metodo para crear un nuevo estudiante a partir de un objeto EstudianteRequestDto,
    // el cual contiene los datos necesarios para crear un estudiante.
    public EstudianteResponseDto crearEstudiante(EstudianteRequestDto RequestDto) {
        Estudiante estudiante = new Estudiante();
        estudiante.setNombreEstudiante(RequestDto.getNombreEstudiante());
        estudiante.setCorreo(RequestDto.getCorreo());
        estudiante.setDocumento(RequestDto.getDocumento());
        //recordar que el set sirve para asignar valores a los atributos y el get para 
        //obtener los valores de los atributos. esto pertenece al principio de encapsulamiento, 
        // que es uno de los pilares de la programacion orientada a objetos.


        //utilizamos el repositorio de estudiante para guardar el nuevo estudiante en la 
        // base de datos
        Estudiante saveEstudiante = estudianteRepository.save(estudiante);
        RequestDto.setId(saveEstudiante.getIdEstudiante());


        //creamos un objeto EstudianteResponseDto para enviar una respuesta con los datos
        // del estudiante creado.
        EstudianteResponseDto ResponseDto = new EstudianteResponseDto();
        ResponseDto.setId(saveEstudiante.getIdEstudiante());
        ResponseDto.setNombreEstudiante(saveEstudiante.getNombreEstudiante()); 
        ResponseDto.setCorreo(saveEstudiante.getCorreo());     
        ResponseDto.setDocumento(saveEstudiante.getDocumento());

        return ResponseDto;
    }

    public List<EstudianteResponseDto> obtenerTodosLosEstudiantes() {
        List<Estudiante> estudiantes = estudianteRepository.findAll();
        List<EstudianteResponseDto> responseDtos = new ArrayList<>();

        for (Estudiante estudiante : estudiantes) {
            EstudianteResponseDto responseDto = new EstudianteResponseDto();
            responseDto.setId(estudiante.getIdEstudiante());
            responseDto.setNombreEstudiante(estudiante.getNombreEstudiante());
            responseDto.setCorreo(estudiante.getCorreo());
            responseDto.setDocumento(estudiante.getDocumento());
            responseDtos.add(responseDto);
        }

        return responseDtos;

    } 
}
