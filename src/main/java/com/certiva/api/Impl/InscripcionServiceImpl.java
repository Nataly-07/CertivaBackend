package com.certiva.api.Impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.certiva.api.DTO.InscripcionDTO;
import com.certiva.api.DTO.Inscripcion.CrearInscripcionDTO;
import com.certiva.api.Entity.Evento;
import com.certiva.api.Entity.Inscripcion;
import com.certiva.api.Entity.Usuario;
import com.certiva.api.Repository.EventoRepository;
import com.certiva.api.Repository.InscripcionRepository;
import com.certiva.api.Repository.UsuarioRepository;
import com.certiva.api.Service.InscripcionService;

@Service
public class InscripcionServiceImpl implements InscripcionService {

    private final InscripcionRepository _inscripcionRepository;
    private final UsuarioRepository _usuarioRepository;
    private final EventoRepository _eventoRepository;

    public InscripcionServiceImpl(
            InscripcionRepository inscripcionRepository,
            UsuarioRepository usuarioRepository,
            EventoRepository eventoRepository) {
        this._inscripcionRepository = inscripcionRepository;
        this._usuarioRepository = usuarioRepository;
        this._eventoRepository = eventoRepository;
    }

    @Override
    public CrearInscripcionDTO crearInscripcion(CrearInscripcionDTO inscripcionDTO) {
        Usuario usuario = _usuarioRepository.findById(inscripcionDTO.getIdUsuario())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        Evento evento = _eventoRepository.findById(inscripcionDTO.getIdEvento())
                .orElseThrow(() -> new RuntimeException("Evento no encontrado"));

        Inscripcion inscripcion = new Inscripcion();
        inscripcion.setEstado(inscripcionDTO.getEstado());
        inscripcion.setPagoRealizado(
                inscripcionDTO.getPagoRealizado() != null ? inscripcionDTO.getPagoRealizado() : false);
        inscripcion.setFechaInscripcion(LocalDateTime.now());
        inscripcion.setUsuario(usuario);
        inscripcion.setEvento(evento);

        _inscripcionRepository.save(inscripcion);
        return inscripcionDTO;
    }

    @Override
    public List<InscripcionDTO> listarInscripciones() {
        return _inscripcionRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public InscripcionDTO actualizarInscripcion(InscripcionDTO inscripcionDTO) {
        throw new UnsupportedOperationException("Unimplemented method 'actualizarInscripcion'");
    }

    @Override
    public String inactivarInscripcion(Long idInscripcion) {
        throw new UnsupportedOperationException("Unimplemented method 'inactivarInscripcion'");
    }

    @Override
    public boolean borrarInscripcion(Long idInscripcion) {
        throw new UnsupportedOperationException("Unimplemented method 'borrarInscripcion'");
    }

    private InscripcionDTO toDTO(Inscripcion inscripcion) {
        InscripcionDTO dto = new InscripcionDTO();
        dto.setIdInscripcion(inscripcion.getIdInscripcion());
        dto.setEstado(inscripcion.getEstado());
        dto.setPagoRealizado(inscripcion.getPagoRealizado());
        dto.setFechaInscripcion(inscripcion.getFechaInscripcion());
        dto.setIdUsuario(inscripcion.getUsuario().getIdUsuario());
        dto.setIdEvento(inscripcion.getEvento().getIdEvento());
        return dto;
    }
}
