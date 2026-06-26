package com.Deklaan.Taller3.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Deklaan.Taller3.Dtos.EstudiantesDto.CursosDto.CursoRequestDto;
import com.Deklaan.Taller3.Dtos.EstudiantesDto.CursosDto.CursoResponseDto;
import com.Deklaan.Taller3.services.CursoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/Curso")
@RequiredArgsConstructor

public class CursoController {
    private final CursoService cursoService;

    @PostMapping("/Crear")
    public void crearCurso (@RequestBody CursoRequestDto cursoRequestDto){
        cursoService.crearCurso(cursoRequestDto);
    }

    @GetMapping("/Listar")
    public List <CursoResponseDto> obtenerTodosLosCursos(){
        return cursoService.obtenerTodosLosCursos();

    }
    
}
