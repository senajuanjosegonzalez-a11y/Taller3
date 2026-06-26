//Representa una persona (entidad) que es un estudiante que toma cursos

package com.Deklaan.Taller3.entities;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.List;

//el jakarta persistence es una especificacion de Java para manejar la persistencia de 
// datos en aplicaciones Java, es decir, para interactuar con bases de datos. 
// Proporciona anotaciones y clases que facilitan la gestión de entidades y sus 
// relaciones con la base de datos.
import jakarta.persistence.*;

//lombok es una biblioteca de Java que se utiliza para reducir el código, es decir, 
// el código repetitivo y tedioso que a menudo se encuentra en las clases Java. 
import lombok.*;





@Entity
@Table (name = "estudiantes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder


public class Estudiante {

    @Id //primary key sirve para identificar cada registro de la tabla
    @GeneratedValue(strategy = GenerationType.IDENTITY)//genera un valor unico para cada registro

    //la anotacion @Column se utiliza para especificar detalles sobre la columna de la base de 
    // datos que se mapea a un campo en una entidad.
    @Column(nullable = false)
    private Long idEstudiante;

    //para asegurar que el valor de la columna no sea nulo
    @Column(nullable = false)
    private String nombreEstudiante;

    //unique para que el correo no se repita en la base de datos
    @Column(unique = true)
    private String correo;

    //para asegurar que la documentacion no se repita
    @Column(unique = true)
    private int  documento;


    @OneToMany (mappedBy = "estudiante")
    private List<Inscripcion>inscripciones;



    
}
