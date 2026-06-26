package com.Deklaan.Taller3.Dtos.EstudiantesDto.CursosDto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class CursoRequestDto {


    private Long id;

    @NotBlank(message = "el nombre no puede estar vacio")
    private String nombreCurso;

    @NotBlank(message = "la descripcion no puede estar vacia")
    private String descripcion;

    @NotBlank(message = "la Duracion del curso no puede estar vacia")
    private int DuracionHoras;

}
