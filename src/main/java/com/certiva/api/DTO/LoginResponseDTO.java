package com.certiva.api.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class LoginResponseDTO {
    private Long idUsuario;
    private String nombres;
    private String correo;
    private String rol;
    //private String token; 
}
