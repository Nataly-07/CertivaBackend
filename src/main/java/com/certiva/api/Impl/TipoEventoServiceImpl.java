package com.certiva.api.Impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.certiva.api.DTO.Evento.CrearTipoEventoDTO;
import com.certiva.api.DTO.TipoEventoDTO;
import com.certiva.api.Entity.TipoEvento;
import com.certiva.api.Repository.TipoEventoRepository;
import com.certiva.api.Service.TipoEventoService;

@Service
public class TipoEventoServiceImpl implements TipoEventoService {

    private final TipoEventoRepository _tipoEventoRepository;
    private final ModelMapper _modelMapper;

    public TipoEventoServiceImpl(TipoEventoRepository tipoEventoRepository, ModelMapper modelMapper) {
        this._tipoEventoRepository = tipoEventoRepository;
        this._modelMapper = modelMapper;
    }

    @Override
    public CrearTipoEventoDTO crearTipoEvento(CrearTipoEventoDTO tipoEventoDTO) {
        TipoEvento tipoEvento = _modelMapper.map(tipoEventoDTO, TipoEvento.class);
        tipoEvento = _tipoEventoRepository.save(tipoEvento);
        return _modelMapper.map(tipoEvento, CrearTipoEventoDTO.class);
    }

    @Override
    public List<TipoEventoDTO> listarTipoEventos() {
        return _tipoEventoRepository.findAll().stream()
                .map(t -> _modelMapper.map(t, TipoEventoDTO.class))
                .toList();
    }

    @Override
    public TipoEventoDTO actualizarTipoEvento(TipoEventoDTO tipoEvento) {
        throw new UnsupportedOperationException("Unimplemented method 'actualizarTipoEvento'");
    }

    @Override
    public String inactivarTipoEvento(Long idTipoEvento) {
        throw new UnsupportedOperationException("Unimplemented method 'inactivarTipoEvento'");
    }

    @Override
    public boolean borrarTipoEvento(Long idTipoEvento) {
        throw new UnsupportedOperationException("Unimplemented method 'borrarTipoEvento'");
    }
}
