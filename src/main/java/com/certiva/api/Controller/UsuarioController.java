package com.certiva.api.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.certiva.api.DTO.Usuario.CrearUsuarioDTO;
import com.certiva.api.DTO.UsuarioDTO;
import com.certiva.api.Service.UsuarioService;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService _usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this._usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<CrearUsuarioDTO> crearUsuario(@RequestBody CrearUsuarioDTO usuarioDTO) {
        CrearUsuarioDTO nuevo = _usuarioService.crearUsuario(usuarioDTO);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<UsuarioDTO>> listarUsuarios() {
        return ResponseEntity.ok(_usuarioService.listarUsuarios());
    }
}
