package com.Deklaan.Taller3.Dtos.EstudiantesDto.InscripcionDto;


import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InscripcionRequestDto {

    @NotBlank(message = "Fecha de inscripcion no puede estar vacia")
    private LocalDate fechaInscripcion;

    private Long idEstudiante;

    private Long idCurso;



    
}
