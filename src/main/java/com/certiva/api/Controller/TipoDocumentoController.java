package com.certiva.api.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.certiva.api.DTO.TipoDocumentoDTO;
import com.certiva.api.DTO.Usuario.CrearTipoDocumentoDTO;
import com.certiva.api.Service.TipoDocumentoService;

@RestController
@RequestMapping("/api/tipos-documento")
public class TipoDocumentoController {

    private final TipoDocumentoService _tipoDocumentoService;

    public TipoDocumentoController(TipoDocumentoService tipoDocumentoService) {
        this._tipoDocumentoService = tipoDocumentoService;
    }

    @PostMapping
    public ResponseEntity<CrearTipoDocumentoDTO> crearTipoDocumento(@RequestBody CrearTipoDocumentoDTO tipoDocumentoDTO) {
        CrearTipoDocumentoDTO nuevo = _tipoDocumentoService.crearTipoDocumento(tipoDocumentoDTO);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TipoDocumentoDTO>> listarTiposDocumento() {
        return ResponseEntity.ok(_tipoDocumentoService.listarTipoDocumentos());
    }
}
