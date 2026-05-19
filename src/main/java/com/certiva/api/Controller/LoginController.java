package com.certiva.api.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.certiva.api.DTO.LoginDTO;
import com.certiva.api.DTO.LoginResponseDTO;
import com.certiva.api.Service.LoginService;

@RestController
@RequestMapping("/api/login")
public class LoginController {

    private final LoginService _loginService;

    public LoginController(LoginService loginService) {
        this._loginService = loginService;
    }

    @PostMapping
    public ResponseEntity<LoginResponseDTO> login(
            @RequestBody LoginDTO loginDTO) {

        return ResponseEntity.ok(
                _loginService.login(loginDTO)
        );
    }

    // @GetMapping("/login")
    // public ResponseEntity<LoginResponseDTO> login(
    //         @RequestParam String correo,
    //         @RequestParam String contraseña) {

    //     LoginDTO dto = new LoginDTO();
    //     dto.setCorreo(correo);
    //     dto.setContraseña(contraseña);

    //     return ResponseEntity.ok(
    //             _loginService.login(dto)
    //     );
    // }
}