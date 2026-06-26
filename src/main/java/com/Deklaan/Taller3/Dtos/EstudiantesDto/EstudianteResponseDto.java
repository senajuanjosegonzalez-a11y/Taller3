//en el response dto se definen los atributos que se esperan enviar en una respuesta
package com.Deklaan.Taller3.Dtos.EstudiantesDto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class EstudianteResponseDto {

    private long id;

    private String nombreEstudiante;
     
    private String correo;

    private int documento;
    
}
