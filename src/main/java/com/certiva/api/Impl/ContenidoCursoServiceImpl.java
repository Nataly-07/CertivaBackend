package com.certiva.api.Impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.certiva.api.DTO.ContenidoCursoDTO;
import com.certiva.api.DTO.ContenidoCurso.CrearContenidoCursoDTO;
import com.certiva.api.Entity.ContenidoCurso;
import com.certiva.api.Entity.Evento;
import com.certiva.api.Repository.ContenidoCursoRepository;
import com.certiva.api.Repository.EventoRepository;
import com.certiva.api.Service.ContenidoCursoService;

@Service
public class ContenidoCursoServiceImpl implements ContenidoCursoService {

    private final ContenidoCursoRepository _contenidoCursoRepository;
    private final EventoRepository _eventoRepository;

    public ContenidoCursoServiceImpl(
            ContenidoCursoRepository contenidoCursoRepository,
            EventoRepository eventoRepository) {
        this._contenidoCursoRepository = contenidoCursoRepository;
        this._eventoRepository = eventoRepository;
    }

    @Override
    public CrearContenidoCursoDTO crearContenidoCurso(CrearContenidoCursoDTO contenidoCursoDTO) {
        Evento evento = _eventoRepository.findById(contenidoCursoDTO.getIdEvento())
                .orElseThrow(() -> new RuntimeException("Evento no encontrado"));

        ContenidoCurso contenido = new ContenidoCurso();
        contenido.setTitulo(contenidoCursoDTO.getTitulo());
        contenido.setDescripcion(contenidoCursoDTO.getDescripcion());
        contenido.setUrlContenido(contenidoCursoDTO.getUrlContenido());
        contenido.setOrden(contenidoCursoDTO.getOrden());
        contenido.setEvento(evento);

        _contenidoCursoRepository.save(contenido);
        return contenidoCursoDTO;
    }

    @Override
    public List<ContenidoCursoDTO> listarContenidosCurso() {
        return _contenidoCursoRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public ContenidoCursoDTO actualizarContenidoCurso(ContenidoCursoDTO contenidoCursoDTO) {
        throw new UnsupportedOperationException("Unimplemented method 'actualizarContenidoCurso'");
    }

    @Override
    public String inactivarContenidoCurso(Long idContenido) {
        throw new UnsupportedOperationException("Unimplemented method 'inactivarContenidoCurso'");
    }

    @Override
    public boolean borrarContenidoCurso(Long idContenido) {
        throw new UnsupportedOperationException("Unimplemented method 'borrarContenidoCurso'");
    }

    private ContenidoCursoDTO toDTO(ContenidoCurso contenido) {
        ContenidoCursoDTO dto = new ContenidoCursoDTO();
        dto.setIdContenido(contenido.getIdContenido());
        dto.setTitulo(contenido.getTitulo());
        dto.setDescripcion(contenido.getDescripcion());
        dto.setUrlContenido(contenido.getUrlContenido());
        dto.setOrden(contenido.getOrden());
        dto.setIdEvento(contenido.getEvento().getIdEvento());
        return dto;
    }
}
