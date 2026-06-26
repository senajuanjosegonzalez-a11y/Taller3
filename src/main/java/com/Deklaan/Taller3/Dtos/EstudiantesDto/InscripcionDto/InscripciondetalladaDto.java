package com.Deklaan.Taller3.Dtos.EstudiantesDto.InscripcionDto;

import java.time.LocalDate;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class InscripciondetalladaDto {
     private Long idInscripcion;
    private LocalDate fechaInscripcion;
    private String estado;
    private Long idEstudiante;
    private String nombreEstudiante;
    private Long idCurso;
    private String nombreCurso;

    
}
