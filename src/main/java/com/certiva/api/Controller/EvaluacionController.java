package com.certiva.api.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.certiva.api.DTO.EvaluacionDTO;
import com.certiva.api.DTO.Evaluacion.CrearEvaluacionDTO;
import com.certiva.api.Service.EvaluacionService;

@RestController
@RequestMapping("/api/evaluaciones")
public class EvaluacionController {

    private final EvaluacionService _evaluacionService;

    public EvaluacionController(EvaluacionService evaluacionService) {
        this._evaluacionService = evaluacionService;
    }

    @PostMapping
    public ResponseEntity<CrearEvaluacionDTO> crearEvaluacion(@RequestBody CrearEvaluacionDTO evaluacionDTO) {
        CrearEvaluacionDTO nuevo = _evaluacionService.crearEvaluacion(evaluacionDTO);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<EvaluacionDTO>> listarEvaluaciones() {
        return ResponseEntity.ok(_evaluacionService.listarEvaluaciones());
    }
}
