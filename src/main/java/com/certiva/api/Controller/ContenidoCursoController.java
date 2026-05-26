package com.certiva.api.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.certiva.api.DTO.ContenidoCursoDTO;
import com.certiva.api.DTO.ContenidoCurso.CrearContenidoCursoDTO;
import com.certiva.api.Service.ContenidoCursoService;

@RestController
@RequestMapping("/api/contenidos-curso")
public class ContenidoCursoController {

    private final ContenidoCursoService _contenidoCursoService;

    public ContenidoCursoController(ContenidoCursoService contenidoCursoService) {
        this._contenidoCursoService = contenidoCursoService;
    }

    @PostMapping
    public ResponseEntity<CrearContenidoCursoDTO> crearContenidoCurso(
            @RequestBody CrearContenidoCursoDTO contenidoCursoDTO) {
        CrearContenidoCursoDTO nuevo = _contenidoCursoService.crearContenidoCurso(contenidoCursoDTO);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ContenidoCursoDTO>> listarContenidosCurso() {
        return ResponseEntity.ok(_contenidoCursoService.listarContenidosCurso());
    }
}
