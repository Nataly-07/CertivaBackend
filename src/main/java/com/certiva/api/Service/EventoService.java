package com.certiva.api.Service;

import java.time.LocalDateTime;
import java.util.List;


import com.certiva.api.DTO.EventoDTO;
import com.certiva.api.DTO.Evento.CrearEventoDTO;


public interface EventoService {

    EventoDTO crearEvento(CrearEventoDTO eventoDTO);

    List<EventoDTO> listarEventos(Boolean soloActivos,
                                  LocalDateTime desde,
                                  LocalDateTime hasta);

    EventoDTO obtenerPorId(Long idEvento);

    EventoDTO actualizarEvento(EventoDTO eventoDTO);

    String inactivarEvento(Long idEvento);

    void borrarEventoLogico(Long idEvento);




}
