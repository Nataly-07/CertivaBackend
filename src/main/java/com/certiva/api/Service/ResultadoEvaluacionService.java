package com.certiva.api.Service;

import java.util.List;

import com.certiva.api.DTO.ResultadoEvaluacionDTO;
import com.certiva.api.DTO.ResultadoEvaluacion.CrearResultadoEvaluacionDTO;

public interface ResultadoEvaluacionService {

    CrearResultadoEvaluacionDTO crearResultadoEvaluacion(CrearResultadoEvaluacionDTO resultadoEvaluacionDTO);

    List<ResultadoEvaluacionDTO> listarResultadosEvaluacion();

    ResultadoEvaluacionDTO actualizarResultadoEvaluacion(ResultadoEvaluacionDTO resultadoEvaluacionDTO);

    String inactivarResultadoEvaluacion(Long id);

    boolean borrarResultadoEvaluacion(Long id);
}
