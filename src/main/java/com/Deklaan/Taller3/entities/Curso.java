package com.Deklaan.Taller3.entities;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.List;

import jakarta.persistence.*;
import lombok.*;

@Entity 
@Table(name = "cursos")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)


    @Column (nullable = false)
    private long idCurso;

    @Column (nullable = false)
    private String nombreCurso;

    @Column (nullable = false)
    private String Descripcion;

    @Column (nullable = false)
    private int DuracionHoras;
    

    @OneToMany(mappedBy = "curso")
    private List<Inscripcion> inscripciones;
}
