package com.certiva.api.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.certiva.api.DTO.InscripcionDTO;
import com.certiva.api.DTO.Inscripcion.CrearInscripcionDTO;
import com.certiva.api.Service.InscripcionService;

@RestController
@RequestMapping("/api/inscripciones")
public class InscripcionController {

    private final InscripcionService _inscripcionService;

    public InscripcionController(InscripcionService inscripcionService) {
        this._inscripcionService = inscripcionService;
    }

    @PostMapping
    public ResponseEntity<CrearInscripcionDTO> crearInscripcion(@RequestBody CrearInscripcionDTO inscripcionDTO) {
        CrearInscripcionDTO nuevo = _inscripcionService.crearInscripcion(inscripcionDTO);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<InscripcionDTO>> listarInscripciones() {
        return ResponseEntity.ok(_inscripcionService.listarInscripciones());
    }
}
