package com.certiva.api.Impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.certiva.api.DTO.ResultadoEventoDTO;
import com.certiva.api.DTO.ResultadoEvento.CrearResultadoEventoDTO;
import com.certiva.api.Entity.Evento;
import com.certiva.api.Entity.ResultadoEvento;
import com.certiva.api.Entity.Usuario;
import com.certiva.api.Repository.EventoRepository;
import com.certiva.api.Repository.ResultadoEventoRepository;
import com.certiva.api.Repository.UsuarioRepository;
import com.certiva.api.Service.ResultadoEventoService;

@Service
public class ResultadoEventoServiceImpl implements ResultadoEventoService {

    private final ResultadoEventoRepository _resultadoEventoRepository;
    private final EventoRepository _eventoRepository;
    private final UsuarioRepository _usuarioRepository;

    public ResultadoEventoServiceImpl(
            ResultadoEventoRepository resultadoEventoRepository,
            EventoRepository eventoRepository,
            UsuarioRepository usuarioRepository) {
        this._resultadoEventoRepository = resultadoEventoRepository;
        this._eventoRepository = eventoRepository;
        this._usuarioRepository = usuarioRepository;
    }

    @Override
    public CrearResultadoEventoDTO crearResultadoEvento(CrearResultadoEventoDTO resultadoEventoDTO) {
        Evento evento = _eventoRepository.findById(resultadoEventoDTO.getIdEvento())
                .orElseThrow(() -> new RuntimeException("Evento no encontrado"));
        Usuario usuario = _usuarioRepository.findById(resultadoEventoDTO.getIdUsuario())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        ResultadoEvento resultado = new ResultadoEvento();
        resultado.setPuntaje(resultadoEventoDTO.getPuntaje());
        resultado.setPosicion(resultadoEventoDTO.getPosicion());
        resultado.setEsGanador(
                resultadoEventoDTO.getEsGanador() != null ? resultadoEventoDTO.getEsGanador() : false);
        resultado.setEvento(evento);
        resultado.setUsuario(usuario);

        _resultadoEventoRepository.save(resultado);
        return resultadoEventoDTO;
    }

    @Override
    public List<ResultadoEventoDTO> listarResultadosEvento() {
        return _resultadoEventoRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public ResultadoEventoDTO actualizarResultadoEvento(ResultadoEventoDTO resultadoEventoDTO) {
        throw new UnsupportedOperationException("Unimplemented method 'actualizarResultadoEvento'");
    }

    @Override
    public String inactivarResultadoEvento(Long id) {
        throw new UnsupportedOperationException("Unimplemented method 'inactivarResultadoEvento'");
    }

    @Override
    public boolean borrarResultadoEvento(Long id) {
        throw new UnsupportedOperationException("Unimplemented method 'borrarResultadoEvento'");
    }

    private ResultadoEventoDTO toDTO(ResultadoEvento resultado) {
        ResultadoEventoDTO dto = new ResultadoEventoDTO();
        dto.setId(resultado.getId());
        dto.setPuntaje(resultado.getPuntaje());
        dto.setPosicion(resultado.getPosicion());
        dto.setEsGanador(resultado.getEsGanador());
        dto.setIdEvento(resultado.getEvento().getIdEvento());
        dto.setIdUsuario(resultado.getUsuario().getIdUsuario());
        return dto;
    }
}
