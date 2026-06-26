package com.Deklaan.Taller3.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Deklaan.Taller3.Dtos.EstudiantesDto.InscripcionDto.InscripcionRequestDto;
import com.Deklaan.Taller3.Dtos.EstudiantesDto.InscripcionDto.InscripciondetalladaDto;
import com.Deklaan.Taller3.entities.Curso;
import com.Deklaan.Taller3.entities.Estudiante;
import com.Deklaan.Taller3.entities.Inscripcion;
import com.Deklaan.Taller3.enums.EnumEstadoCursos;
import com.Deklaan.Taller3.repositorys.CursoRepository;
import com.Deklaan.Taller3.repositorys.EstudianteRepository;
import com.Deklaan.Taller3.repositorys.InscripcionRepository;


@Service
public class InscripcionService {
    private InscripciondetalladaDto convertiDto (Inscripcion inscripcion){

        InscripciondetalladaDto total = new InscripciondetalladaDto();

        total.setIdInscripcion(inscripcion.getIdInscripcion());
        total.setFechaInscripcion(inscripcion.getFechaInscripcion());
        total.setEstado(inscripcion.getEstado().name());
        total.setIdEstudiante(inscripcion.getEstudiante().getIdEstudiante());
        total.setNombreEstudiante(inscripcion.getEstudiante().getNombreEstudiante());
        total.setIdCurso(inscripcion.getCurso().getIdCurso());
        total.setNombreCurso(inscripcion.getCurso().getNombreCurso());
        return (total);
    }
    @Autowired
    private InscripcionRepository inscripcionRepository;

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Autowired
    private CursoRepository cursoRepository;

    public InscripciondetalladaDto crearInscripcion(InscripcionRequestDto requestDto){

        Estudiante estudiante = estudianteRepository
                .findById(requestDto.getIdEstudiante())
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));

        Curso curso = cursoRepository
                .findById(requestDto.getIdCurso())
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));
        
        Inscripcion inscripcion = new Inscripcion();

        inscripcion.setFechaInscripcion(requestDto.getFechaInscripcion());
        inscripcion.setEstado(EnumEstadoCursos.Activo);
        inscripcion.setEstudiante(estudiante);
        inscripcion.setCurso(curso);

        Inscripcion inscripcionguardada = inscripcionRepository.save(inscripcion);
        return convertiDto(inscripcionguardada);
    }

    public List<InscripciondetalladaDto> obtenerInscripcion() {
        List <Inscripcion> inscripcion = inscripcionRepository.findAll();
        List <InscripciondetalladaDto> respuesta = new ArrayList<>();

        for (Inscripcion inscripcion2 : inscripcion){
            respuesta.add(convertiDto(inscripcion2));
        }

        return respuesta;
    }

   public InscripciondetalladaDto cambiarEstado(
            Long id,
            EnumEstadoCursos estado) {

            Inscripcion inscripcion = inscripcionRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Inscripcion no encontrada"));
            
            inscripcion.setEstado(estado);

            Inscripcion inscripcionActualizada = inscripcionRepository.save(inscripcion);

            return convertiDto(inscripcionActualizada);
    }
    
    
}
