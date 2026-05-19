package com.certiva.api.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.certiva.api.DTO.Rol.CrearRolDTO;
import com.certiva.api.DTO.Rol.RolDTO;
import com.certiva.api.Service.RolService;

/* import io.swagger.v3.oas.annotations.parameters.RequestBody; */
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/roles")
public class RolController {
    private final RolService _rolService;

    public RolController(RolService rolService) {
        this._rolService = rolService;
    }

    // Crear un nuevo rol
    @PostMapping
    public ResponseEntity<CrearRolDTO> crearRol(@RequestBody CrearRolDTO rolDTO) {

        CrearRolDTO nuevoRol = _rolService.crearRol(rolDTO);        
        return new ResponseEntity<>(nuevoRol, HttpStatus.CREATED);
    }

    // Listar todos los roles
    @GetMapping
    public ResponseEntity<List<RolDTO>> listarRoles() {
        List<RolDTO> roles = _rolService.listarRoles();
        return ResponseEntity.ok(roles);
    }

    /*
     // Obtener rol por ID
    @GetMapping("/{id}")
    public ResponseEntity<RolDTO> obtenerRolPorId(@PathVariable Long id) {
        RolDTO rol = rolService.obtenerRolPorId(id);
        return ResponseEntity.ok(rol);
    }

    // Actualizar rol
    @PutMapping("/{id}")
    public ResponseEntity<RolDTO> actualizarRol(@PathVariable Long id, @RequestBody RolDTO rolDTO) {
        rolDTO.setIdRol(id); // Asegurarse de que el ID sea el correcto
        RolDTO rolActualizado = rolService.actualizarRol(rolDTO);
        return ResponseEntity.ok(rolActualizado);
    }

    // Borrar rol
    @DeleteMapping("/{id}")
    public ResponseEntity<RolDTO> borrarRol(@PathVariable Long id) {
        RolDTO rolEliminado = rolService.borrarRol(id);
        return ResponseEntity.ok(rolEliminado);
    }
    */
}
    