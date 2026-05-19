package com.certiva.api.DTO;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EventoDTO {

    private Long idEvento;

    private String titulo;

    private String descripcion;

    private Double costo;

    private Integer cupos;

    private LocalDateTime fechaInicio;

    private LocalDateTime fechaFin;

    private Boolean estado;

    private Long idTipoEvento;

    private Long idCreador;
}
