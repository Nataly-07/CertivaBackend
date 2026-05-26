package com.certiva.api.Impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.certiva.api.DTO.PagoDTO;
import com.certiva.api.DTO.Pago.CrearPagoDTO;
import com.certiva.api.Entity.Inscripcion;
import com.certiva.api.Entity.Pago;
import com.certiva.api.Repository.InscripcionRepository;
import com.certiva.api.Repository.PagoRepository;
import com.certiva.api.Service.PagoService;

@Service
public class PagoServiceImpl implements PagoService {

    private final PagoRepository _pagoRepository;
    private final InscripcionRepository _inscripcionRepository;

    public PagoServiceImpl(PagoRepository pagoRepository, InscripcionRepository inscripcionRepository) {
        this._pagoRepository = pagoRepository;
        this._inscripcionRepository = inscripcionRepository;
    }

    @Override
    public CrearPagoDTO crearPago(CrearPagoDTO pagoDTO) {
        Inscripcion inscripcion = _inscripcionRepository.findById(pagoDTO.getIdInscripcion())
                .orElseThrow(() -> new RuntimeException("Inscripción no encontrada"));

        Pago pago = new Pago();
        pago.setMonto(pagoDTO.getMonto());
        pago.setEstado(pagoDTO.getEstado());
        pago.setMetodoPago(pagoDTO.getMetodoPago());
        pago.setFechaPago(LocalDateTime.now());
        pago.setInscripcion(inscripcion);

        _pagoRepository.save(pago);
        return pagoDTO;
    }

    @Override
    public List<PagoDTO> listarPagos() {
        return _pagoRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public PagoDTO actualizarPago(PagoDTO pagoDTO) {
        throw new UnsupportedOperationException("Unimplemented method 'actualizarPago'");
    }

    @Override
    public String inactivarPago(Long idPago) {
        throw new UnsupportedOperationException("Unimplemented method 'inactivarPago'");
    }

    @Override
    public boolean borrarPago(Long idPago) {
        throw new UnsupportedOperationException("Unimplemented method 'borrarPago'");
    }

    private PagoDTO toDTO(Pago pago) {
        PagoDTO dto = new PagoDTO();
        dto.setIdPago(pago.getIdPago());
        dto.setMonto(pago.getMonto());
        dto.setEstado(pago.getEstado());
        dto.setMetodoPago(pago.getMetodoPago());
        dto.setFechaPago(pago.getFechaPago());
        dto.setIdInscripcion(pago.getInscripcion().getIdInscripcion());
        return dto;
    }
}
