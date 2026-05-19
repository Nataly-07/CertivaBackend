package com.certiva.api.Impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.certiva.api.DTO.TipoDocumentoDTO;
import com.certiva.api.DTO.Usuario.CrearTipoDocumentoDTO;
import com.certiva.api.Entity.TipoDocumento;
import com.certiva.api.Repository.TipoDocumentoRepository;
import com.certiva.api.Service.TipoDocumentoService;

@Service
public class TipoDocumentoServiceImpl implements TipoDocumentoService {

    private final TipoDocumentoRepository _tipoDocumentoRepository;
    private final ModelMapper _modelMapper;

    public TipoDocumentoServiceImpl(TipoDocumentoRepository tipoDocumentoRepository, ModelMapper modelMapper) {
        this._tipoDocumentoRepository = tipoDocumentoRepository;
        this._modelMapper = modelMapper;
    }

    @Override
    public CrearTipoDocumentoDTO crearTipoDocumento(CrearTipoDocumentoDTO tipoDocumentoDTO) {
        TipoDocumento tipoDocumento = _modelMapper.map(tipoDocumentoDTO, TipoDocumento.class);
        tipoDocumento = _tipoDocumentoRepository.save(tipoDocumento);
        return _modelMapper.map(tipoDocumento, CrearTipoDocumentoDTO.class);
    }

    @Override
    public List<TipoDocumentoDTO> listarTipoDocumentos() {
        return _tipoDocumentoRepository.findAll().stream()
                .map(t -> _modelMapper.map(t, TipoDocumentoDTO.class))
                .toList();
    }

    @Override
    public TipoDocumentoDTO actualizarTipoDocumento(TipoDocumentoDTO tipoDocumento) {
        throw new UnsupportedOperationException("Unimplemented method 'actualizarTipoDocumento'");
    }

    @Override
    public String inactivarTipoDocumento(Long idTipoDocumento) {
        throw new UnsupportedOperationException("Unimplemented method 'inactivarTipoDocumento'");
    }

    @Override
    public boolean borrarTipoDocumento(Long idTipoDocumento) {
        throw new UnsupportedOperationException("Unimplemented method 'borrarTipoDocumento'");
    }
}
