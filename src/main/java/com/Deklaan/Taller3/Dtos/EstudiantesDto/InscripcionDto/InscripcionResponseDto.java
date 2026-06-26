package com.Deklaan.Taller3.Dtos.EstudiantesDto.InscripcionDto;

import java.time.LocalDate;

import com.Deklaan.Taller3.Dtos.EstudiantesDto.CursosDto.CursoRequestDto;
import com.Deklaan.Taller3.Dtos.EstudiantesDto.EstudianteResponseDto;
import lombok.*;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InscripcionResponseDto {
    private Long idInscripcion;
    private LocalDate fechaInscripcion;
    private String estado;

    //inyectamos los dtos de estudiante y cursos para mostrar toda la informacion 
    private EstudianteResponseDto estudiante;
    private CursoRequestDto curso;

    
}
