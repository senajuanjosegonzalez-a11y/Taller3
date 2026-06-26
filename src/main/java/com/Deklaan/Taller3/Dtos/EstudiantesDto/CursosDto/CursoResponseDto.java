package com.Deklaan.Taller3.Dtos.EstudiantesDto.CursosDto;


import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor


public class CursoResponseDto {

    private Long id;

    private String nombre;

    private String descripcion;

    private int DuracionHoras;
    
}
