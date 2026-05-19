package com.certiva.api.DTO.Usuario;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CrearUsuarioDTO {

    private String nombres;

    private String apellidos;

    private String numeroDocumento;

    private String correo;

    private String contraseña;

    private Long idTipoDocumento;

    private Long idRol;
}
