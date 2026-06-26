package com.Deklaan.Taller3.entities;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;


import java.time.LocalDate;

import com.Deklaan.Taller3.enums.EnumEstadoCursos;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table (name = "Inscripciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Inscripcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column (nullable = false)
    private Long idInscripcion;

    @Column (nullable = false)
    private LocalDate fechaInscripcion;

    @Enumerated(EnumType.STRING)
    private EnumEstadoCursos   estado;


    @ManyToOne
    @JoinColumn (name = "estudiante_id")
    private Estudiante estudiante;

    @ManyToOne
    @JoinColumn(name = "curso_id")
    private Curso curso;
    


    
}
