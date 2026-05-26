package com.certiva.api.Service;

import java.util.List;

import com.certiva.api.DTO.ResultadoEventoDTO;
import com.certiva.api.DTO.ResultadoEvento.CrearResultadoEventoDTO;

public interface ResultadoEventoService {

    CrearResultadoEventoDTO crearResultadoEvento(CrearResultadoEventoDTO resultadoEventoDTO);

    List<ResultadoEventoDTO> listarResultadosEvento();

    ResultadoEventoDTO actualizarResultadoEvento(ResultadoEventoDTO resultadoEventoDTO);

    String inactivarResultadoEvento(Long id);

    boolean borrarResultadoEvento(Long id);
}
