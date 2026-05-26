package com.certiva.api.Impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.certiva.api.DTO.EvaluacionDTO;
import com.certiva.api.DTO.Evaluacion.CrearEvaluacionDTO;
import com.certiva.api.Entity.Evaluacion;
import com.certiva.api.Entity.Evento;
import com.certiva.api.Repository.EvaluacionRepository;
import com.certiva.api.Repository.EventoRepository;
import com.certiva.api.Service.EvaluacionService;

@Service
public class EvaluacionServiceImpl implements EvaluacionService {

    private final EvaluacionRepository _evaluacionRepository;
    private final EventoRepository _eventoRepository;

    public EvaluacionServiceImpl(
            EvaluacionRepository evaluacionRepository,
            EventoRepository eventoRepository) {
        this._evaluacionRepository = evaluacionRepository;
        this._eventoRepository = eventoRepository;
    }

    @Override
    public CrearEvaluacionDTO crearEvaluacion(CrearEvaluacionDTO evaluacionDTO) {
        Evento evento = _eventoRepository.findById(evaluacionDTO.getIdEvento())
                .orElseThrow(() -> new RuntimeException("Evento no encontrado"));

        Evaluacion evaluacion = new Evaluacion();
        evaluacion.setTitulo(evaluacionDTO.getTitulo());
        evaluacion.setPuntajeAprobacion(evaluacionDTO.getPuntajeAprobacion());
        evaluacion.setEvento(evento);

        _evaluacionRepository.save(evaluacion);
        return evaluacionDTO;
    }

    @Override
    public List<EvaluacionDTO> listarEvaluaciones() {
        return _evaluacionRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public EvaluacionDTO actualizarEvaluacion(EvaluacionDTO evaluacionDTO) {
        throw new UnsupportedOperationException("Unimplemented method 'actualizarEvaluacion'");
    }

    @Override
    public String inactivarEvaluacion(Long idEvaluacion) {
        throw new UnsupportedOperationException("Unimplemented method 'inactivarEvaluacion'");
    }

    @Override
    public boolean borrarEvaluacion(Long idEvaluacion) {
        throw new UnsupportedOperationException("Unimplemented method 'borrarEvaluacion'");
    }

    private EvaluacionDTO toDTO(Evaluacion evaluacion) {
        EvaluacionDTO dto = new EvaluacionDTO();
        dto.setIdEvaluacion(evaluacion.getIdEvaluacion());
        dto.setTitulo(evaluacion.getTitulo());
        dto.setPuntajeAprobacion(evaluacion.getPuntajeAprobacion());
        dto.setIdEvento(evaluacion.getEvento().getIdEvento());
        return dto;
    }
}
