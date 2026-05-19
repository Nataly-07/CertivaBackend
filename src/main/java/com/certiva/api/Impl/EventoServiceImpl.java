package com.certiva.api.Impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.certiva.api.DTO.Evento.CrearEventoDTO;
import com.certiva.api.DTO.EventoDTO;
import com.certiva.api.Entity.Evento;
import com.certiva.api.Entity.TipoEvento;
import com.certiva.api.Entity.Usuario;
import com.certiva.api.Repository.EventoRepository;
import com.certiva.api.Repository.TipoEventoRepository;
import com.certiva.api.Repository.UsuarioRepository;
import com.certiva.api.Service.EventoService;

@Service
public class EventoServiceImpl implements EventoService {

    private final EventoRepository _eventoRepository;
    private final TipoEventoRepository _tipoEventoRepository;
    private final UsuarioRepository _usuarioRepository;

    public EventoServiceImpl(
            EventoRepository eventoRepository,
            TipoEventoRepository tipoEventoRepository,
            UsuarioRepository usuarioRepository) {
        this._eventoRepository = eventoRepository;
        this._tipoEventoRepository = tipoEventoRepository;
        this._usuarioRepository = usuarioRepository;
    }

    @Override
    public EventoDTO crearEvento(CrearEventoDTO eventoDTO) {
        TipoEvento tipoEvento = _tipoEventoRepository.findById(eventoDTO.getIdTipoEvento())
                .orElseThrow(() -> new RuntimeException("Tipo de evento no encontrado"));
        Usuario creador = _usuarioRepository.findById(eventoDTO.getIdCreador())
                .orElseThrow(() -> new RuntimeException("Usuario creador no encontrado"));

        Evento evento = new Evento();
        evento.setTitulo(eventoDTO.getTitulo());
        evento.setDescripcion(eventoDTO.getDescripcion());
        evento.setCosto(eventoDTO.getCosto());
        evento.setCupos(eventoDTO.getCupos());
        evento.setFechaInicio(eventoDTO.getFechaInicio());
        evento.setFechaFin(eventoDTO.getFechaFin());
        evento.setEstado(true);
        evento.setTipoEvento(tipoEvento);
        evento.setCreador(creador);

        evento = _eventoRepository.save(evento);
        return toDTO(evento);
    }

    @Override
    public List<EventoDTO> listarEventos(Boolean soloActivos, LocalDateTime desde, LocalDateTime hasta) {
        return _eventoRepository.findAll().stream()
                .filter(e -> soloActivos == null || !soloActivos || Boolean.TRUE.equals(e.getEstado()))
                .filter(e -> desde == null || !e.getFechaInicio().isBefore(desde))
                .filter(e -> hasta == null || !e.getFechaFin().isAfter(hasta))
                .map(this::toDTO)
                .toList();
    }

    @Override
    public EventoDTO obtenerPorId(Long idEvento) {
        Evento evento = _eventoRepository.findById(idEvento)
                .orElseThrow(() -> new RuntimeException("Evento no encontrado"));
        return toDTO(evento);
    }

    @Override
    public EventoDTO actualizarEvento(EventoDTO eventoDTO) {
        throw new UnsupportedOperationException("Unimplemented method 'actualizarEvento'");
    }

    @Override
    public String inactivarEvento(Long idEvento) {
        throw new UnsupportedOperationException("Unimplemented method 'inactivarEvento'");
    }

    @Override
    public void borrarEventoLogico(Long idEvento) {
        throw new UnsupportedOperationException("Unimplemented method 'borrarEventoLogico'");
    }

    private EventoDTO toDTO(Evento evento) {
        EventoDTO dto = new EventoDTO();
        dto.setIdEvento(evento.getIdEvento());
        dto.setTitulo(evento.getTitulo());
        dto.setDescripcion(evento.getDescripcion());
        dto.setCosto(evento.getCosto());
        dto.setCupos(evento.getCupos());
        dto.setFechaInicio(evento.getFechaInicio());
        dto.setFechaFin(evento.getFechaFin());
        dto.setEstado(evento.getEstado());
        dto.setIdTipoEvento(evento.getTipoEvento().getIdTipoEvento());
        dto.setIdCreador(evento.getCreador().getIdUsuario());
        return dto;
    }
}
