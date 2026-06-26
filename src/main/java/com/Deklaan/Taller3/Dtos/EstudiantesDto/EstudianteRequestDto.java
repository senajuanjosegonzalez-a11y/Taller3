//en el reques dto se definen los atributos que se esperan recibir en una solicitud 
//para crear o actualizar un estudiante.

package com.Deklaan.Taller3.Dtos.EstudiantesDto;

import lombok.Data;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;


@Data
@AllArgsConstructor
@NoArgsConstructor

public class EstudianteRequestDto {
    
    
    private Long id;

    @NotBlank(message = "el nombre no puede estar vacio")
    private String nombreEstudiante;

    @Email(message = "el correo debe de ser valido")
    private String correo;

    @NotBlank(message = "el documento no puede estar vacio")
    private int documento;
}
