package com.certiva.api.DTO.Inscripcion;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CrearInscripcionDTO {

    private String estado;

    private Boolean pagoRealizado;

    private Long idUsuario;

    private Long idEvento;
}
