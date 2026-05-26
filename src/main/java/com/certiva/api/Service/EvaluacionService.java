package com.certiva.api.Service;

import java.util.List;

import com.certiva.api.DTO.EvaluacionDTO;
import com.certiva.api.DTO.Evaluacion.CrearEvaluacionDTO;

public interface EvaluacionService {

    CrearEvaluacionDTO crearEvaluacion(CrearEvaluacionDTO evaluacionDTO);

    List<EvaluacionDTO> listarEvaluaciones();

    EvaluacionDTO actualizarEvaluacion(EvaluacionDTO evaluacionDTO);

    String inactivarEvaluacion(Long idEvaluacion);

    boolean borrarEvaluacion(Long idEvaluacion);
}
