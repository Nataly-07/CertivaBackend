package com.certiva.api.DTO.Rol;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RolDTO {

    private Long idRol;

    private String nombre;

    private String descripcion;
}

