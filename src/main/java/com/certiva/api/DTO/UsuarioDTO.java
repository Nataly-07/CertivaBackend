package com.certiva.api.DTO;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDTO {

    private Long idUsuario;

    private String nombres;

    private String apellidos;

    private String numeroDocumento;

    private String correo;

    private Boolean estado;

    private LocalDateTime fechaRegistro;

    private Long idTipoDocumento;

    private Long idRol;
}
