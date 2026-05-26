package com.certiva.api.DTO.Certificado;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CrearCertificadoDTO {

    private String tipoCertificado;

    private String codigoValidacion;

    private Long idUsuario;

    private Long idEvento;
}
