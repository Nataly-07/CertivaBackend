package com.certiva.api.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.certiva.api.DTO.Evento.CrearTipoEventoDTO;
import com.certiva.api.DTO.TipoEventoDTO;
import com.certiva.api.Service.TipoEventoService;

@RestController
@RequestMapping("/api/tipos-evento")
public class TipoEventoController {

    private final TipoEventoService _tipoEventoService;

    public TipoEventoController(TipoEventoService tipoEventoService) {
        this._tipoEventoService = tipoEventoService;
    }

    @PostMapping
    public ResponseEntity<CrearTipoEventoDTO> crearTipoEvento(@RequestBody CrearTipoEventoDTO tipoEventoDTO) {
        CrearTipoEventoDTO nuevo = _tipoEventoService.crearTipoEvento(tipoEventoDTO);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TipoEventoDTO>> listarTiposEvento() {
        return ResponseEntity.ok(_tipoEventoService.listarTipoEventos());
    }
}
