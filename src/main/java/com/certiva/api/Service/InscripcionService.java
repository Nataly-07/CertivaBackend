package com.certiva.api.Service;

import java.util.List;

import com.certiva.api.DTO.InscripcionDTO;
import com.certiva.api.DTO.Inscripcion.CrearInscripcionDTO;

public interface InscripcionService {

    CrearInscripcionDTO crearInscripcion(CrearInscripcionDTO inscripcionDTO);

    List<InscripcionDTO> listarInscripciones();

    InscripcionDTO actualizarInscripcion(InscripcionDTO inscripcionDTO);

    String inactivarInscripcion(Long idInscripcion);

    boolean borrarInscripcion(Long idInscripcion);
}
