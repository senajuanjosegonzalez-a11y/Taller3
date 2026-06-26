package com.Deklaan.Taller3.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import lombok.Data;

import com.Deklaan.Taller3.Dtos.EstudiantesDto.CursosDto.CursoRequestDto;
import com.Deklaan.Taller3.Dtos.EstudiantesDto.CursosDto.CursoResponseDto;
import com.Deklaan.Taller3.entities.Curso;
import com.Deklaan.Taller3.repositorys.CursoRepository;



@Data
@RequiredArgsConstructor
@Service

public class CursoService {
    
    private final CursoRepository cursoRepository;


    public CursoResponseDto crearCurso(CursoRequestDto RequestDto) {
        Curso curso = new Curso();
        curso.setNombreCurso(RequestDto.getNombreCurso());
        curso.setDescripcion(RequestDto.getDescripcion());
        curso.setDuracionHoras(RequestDto.getDuracionHoras());

        Curso saveCurso = cursoRepository.save(curso);
        RequestDto.setId(saveCurso.getIdCurso());

        CursoResponseDto ResponseDto = new CursoResponseDto();
        ResponseDto.setId(saveCurso.getIdCurso());
        ResponseDto.setNombre(saveCurso.getNombreCurso()); 
        ResponseDto.setDescripcion(saveCurso.getDescripcion());     
        ResponseDto.setDuracionHoras(saveCurso.getDuracionHoras());

        return ResponseDto;
    }

    public List <CursoResponseDto> obtenerTodosLosCursos () {
        List <Curso> cursos = cursoRepository.findAll();
        List <CursoResponseDto> responseDtos = new ArrayList<>();

        for (Curso curso : cursos) {
            CursoResponseDto responseDto = new CursoResponseDto();  
            responseDto.setId(curso.getIdCurso());
            responseDto.setNombre(curso.getNombreCurso());
            responseDto.setDescripcion(curso.getDescripcion());
            responseDto.setDuracionHoras(curso.getDuracionHoras());
            responseDtos.add(responseDto);    
        }
        return responseDtos;
        }
}
