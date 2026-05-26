package com.certiva.api.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.certiva.api.DTO.CertificadoDTO;
import com.certiva.api.DTO.Certificado.CrearCertificadoDTO;
import com.certiva.api.Service.CertificadoService;

@RestController
@RequestMapping("/api/certificados")
public class CertificadoController {

    private final CertificadoService _certificadoService;

    public CertificadoController(CertificadoService certificadoService) {
        this._certificadoService = certificadoService;
    }

    @PostMapping
    public ResponseEntity<CrearCertificadoDTO> crearCertificado(@RequestBody CrearCertificadoDTO certificadoDTO) {
        CrearCertificadoDTO nuevo = _certificadoService.crearCertificado(certificadoDTO);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CertificadoDTO>> listarCertificados() {
        return ResponseEntity.ok(_certificadoService.listarCertificados());
    }
}
