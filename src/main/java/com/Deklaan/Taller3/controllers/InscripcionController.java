package com.Deklaan.Taller3.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Deklaan.Taller3.Dtos.EstudiantesDto.InscripcionDto.InscripcionRequestDto;
import com.Deklaan.Taller3.Dtos.EstudiantesDto.InscripcionDto.InscripciondetalladaDto;
import com.Deklaan.Taller3.enums.EnumEstadoCursos;
import com.Deklaan.Taller3.services.InscripcionService;

@RestController
@RequestMapping("/Inscripcion")
public class InscripcionController {
    
    @Autowired
    private InscripcionService inscripcionService;

    @PostMapping("/crear")
    public ResponseEntity<InscripciondetalladaDto> crearIncripcion(@RequestBody InscripcionRequestDto requestDto) {
        InscripciondetalladaDto respuesta = inscripcionService.crearInscripcion(requestDto);
        return new ResponseEntity<>(respuesta, HttpStatus.CREATED);
    }

     @GetMapping
    public ResponseEntity<List<InscripciondetalladaDto>> obtenerInscripcion() {
        return ResponseEntity.ok(inscripcionService.obtenerInscripcion());
    }

        @PatchMapping("/{id}/estado")
    public ResponseEntity<InscripciondetalladaDto> cambiarEstado(
            @PathVariable Long id,
            @RequestParam EnumEstadoCursos estado) {

        InscripciondetalladaDto respuesta =
                inscripcionService.cambiarEstado(id, estado);

        return ResponseEntity.ok(respuesta);
    }

    
    
}
