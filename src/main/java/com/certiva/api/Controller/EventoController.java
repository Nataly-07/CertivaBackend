package com.certiva.api.Controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.certiva.api.DTO.Evento.CrearEventoDTO;
import com.certiva.api.DTO.EventoDTO;
import com.certiva.api.Service.EventoService;

@RestController
@RequestMapping("/api/eventos")
public class EventoController {

    private final EventoService _eventoService;

    public EventoController(EventoService eventoService) {
        this._eventoService = eventoService;
    }

    @PostMapping
    public ResponseEntity<EventoDTO> crearEvento(@RequestBody CrearEventoDTO eventoDTO) {
        EventoDTO nuevo = _eventoService.crearEvento(eventoDTO);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<EventoDTO>> listarEventos(
            @RequestParam(required = false) Boolean soloActivos,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime desde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime hasta) {
        return ResponseEntity.ok(_eventoService.listarEventos(soloActivos, desde, hasta));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventoDTO> obtenerEventoPorId(@PathVariable Long id) {
        return ResponseEntity.ok(_eventoService.obtenerPorId(id));
    }
}
