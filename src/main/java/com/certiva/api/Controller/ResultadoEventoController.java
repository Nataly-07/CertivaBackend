package com.certiva.api.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.certiva.api.DTO.ResultadoEventoDTO;
import com.certiva.api.DTO.ResultadoEvento.CrearResultadoEventoDTO;
import com.certiva.api.Service.ResultadoEventoService;

@RestController
@RequestMapping("/api/resultados-evento")
public class ResultadoEventoController {

    private final ResultadoEventoService _resultadoEventoService;

    public ResultadoEventoController(ResultadoEventoService resultadoEventoService) {
        this._resultadoEventoService = resultadoEventoService;
    }

    @PostMapping
    public ResponseEntity<CrearResultadoEventoDTO> crearResultadoEvento(
            @RequestBody CrearResultadoEventoDTO resultadoEventoDTO) {
        CrearResultadoEventoDTO nuevo = _resultadoEventoService.crearResultadoEvento(resultadoEventoDTO);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ResultadoEventoDTO>> listarResultadosEvento() {
        return ResponseEntity.ok(_resultadoEventoService.listarResultadosEvento());
    }
}
