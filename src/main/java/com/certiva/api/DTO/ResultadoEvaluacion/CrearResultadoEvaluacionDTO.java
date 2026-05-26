package com.certiva.api.DTO.ResultadoEvaluacion;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CrearResultadoEvaluacionDTO {

    private Double nota;

    private Boolean aprobado;

    private Long idInscripcion;
}
