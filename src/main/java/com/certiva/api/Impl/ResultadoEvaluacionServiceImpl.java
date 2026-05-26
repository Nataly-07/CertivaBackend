package com.certiva.api.Impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.certiva.api.DTO.ResultadoEvaluacionDTO;
import com.certiva.api.DTO.ResultadoEvaluacion.CrearResultadoEvaluacionDTO;
import com.certiva.api.Entity.Inscripcion;
import com.certiva.api.Entity.ResultadoEvaluacion;
import com.certiva.api.Repository.InscripcionRepository;
import com.certiva.api.Repository.ResultadoEvaluacionRepository;
import com.certiva.api.Service.ResultadoEvaluacionService;

@Service
public class ResultadoEvaluacionServiceImpl implements ResultadoEvaluacionService {

    private final ResultadoEvaluacionRepository _resultadoEvaluacionRepository;
    private final InscripcionRepository _inscripcionRepository;

    public ResultadoEvaluacionServiceImpl(
            ResultadoEvaluacionRepository resultadoEvaluacionRepository,
            InscripcionRepository inscripcionRepository) {
        this._resultadoEvaluacionRepository = resultadoEvaluacionRepository;
        this._inscripcionRepository = inscripcionRepository;
    }

    @Override
    public CrearResultadoEvaluacionDTO crearResultadoEvaluacion(CrearResultadoEvaluacionDTO resultadoEvaluacionDTO) {
        Inscripcion inscripcion = _inscripcionRepository.findById(resultadoEvaluacionDTO.getIdInscripcion())
                .orElseThrow(() -> new RuntimeException("Inscripción no encontrada"));

        ResultadoEvaluacion resultado = new ResultadoEvaluacion();
        resultado.setNota(resultadoEvaluacionDTO.getNota());
        resultado.setAprobado(resultadoEvaluacionDTO.getAprobado());
        resultado.setInscripcion(inscripcion);

        _resultadoEvaluacionRepository.save(resultado);
        return resultadoEvaluacionDTO;
    }

    @Override
    public List<ResultadoEvaluacionDTO> listarResultadosEvaluacion() {
        return _resultadoEvaluacionRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public ResultadoEvaluacionDTO actualizarResultadoEvaluacion(ResultadoEvaluacionDTO resultadoEvaluacionDTO) {
        throw new UnsupportedOperationException("Unimplemented method 'actualizarResultadoEvaluacion'");
    }

    @Override
    public String inactivarResultadoEvaluacion(Long id) {
        throw new UnsupportedOperationException("Unimplemented method 'inactivarResultadoEvaluacion'");
    }

    @Override
    public boolean borrarResultadoEvaluacion(Long id) {
        throw new UnsupportedOperationException("Unimplemented method 'borrarResultadoEvaluacion'");
    }

    private ResultadoEvaluacionDTO toDTO(ResultadoEvaluacion resultado) {
        ResultadoEvaluacionDTO dto = new ResultadoEvaluacionDTO();
        dto.setId(resultado.getId());
        dto.setNota(resultado.getNota());
        dto.setAprobado(resultado.getAprobado());
        dto.setIdInscripcion(resultado.getInscripcion().getIdInscripcion());
        return dto;
    }
}
