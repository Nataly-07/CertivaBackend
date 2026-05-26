package com.certiva.api.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.certiva.api.DTO.ResultadoEvaluacionDTO;
import com.certiva.api.DTO.ResultadoEvaluacion.CrearResultadoEvaluacionDTO;
import com.certiva.api.Service.ResultadoEvaluacionService;

@RestController
@RequestMapping("/api/resultados-evaluacion")
public class ResultadoEvaluacionController {

    private final ResultadoEvaluacionService _resultadoEvaluacionService;

    public ResultadoEvaluacionController(ResultadoEvaluacionService resultadoEvaluacionService) {
        this._resultadoEvaluacionService = resultadoEvaluacionService;
    }

    @PostMapping
    public ResponseEntity<CrearResultadoEvaluacionDTO> crearResultadoEvaluacion(
            @RequestBody CrearResultadoEvaluacionDTO resultadoEvaluacionDTO) {
        CrearResultadoEvaluacionDTO nuevo = _resultadoEvaluacionService.crearResultadoEvaluacion(resultadoEvaluacionDTO);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ResultadoEvaluacionDTO>> listarResultadosEvaluacion() {
        return ResponseEntity.ok(_resultadoEvaluacionService.listarResultadosEvaluacion());
    }
}
