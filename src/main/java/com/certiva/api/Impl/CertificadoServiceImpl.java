package com.certiva.api.Impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.certiva.api.DTO.CertificadoDTO;
import com.certiva.api.DTO.Certificado.CrearCertificadoDTO;
import com.certiva.api.Entity.Certificado;
import com.certiva.api.Entity.Evento;
import com.certiva.api.Entity.Usuario;
import com.certiva.api.Repository.CertificadoRepository;
import com.certiva.api.Repository.EventoRepository;
import com.certiva.api.Repository.UsuarioRepository;
import com.certiva.api.Service.CertificadoService;

@Service
public class CertificadoServiceImpl implements CertificadoService {

    private final CertificadoRepository _certificadoRepository;
    private final UsuarioRepository _usuarioRepository;
    private final EventoRepository _eventoRepository;

    public CertificadoServiceImpl(
            CertificadoRepository certificadoRepository,
            UsuarioRepository usuarioRepository,
            EventoRepository eventoRepository) {
        this._certificadoRepository = certificadoRepository;
        this._usuarioRepository = usuarioRepository;
        this._eventoRepository = eventoRepository;
    }

    @Override
    public CrearCertificadoDTO crearCertificado(CrearCertificadoDTO certificadoDTO) {
        Usuario usuario = _usuarioRepository.findById(certificadoDTO.getIdUsuario())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        Evento evento = _eventoRepository.findById(certificadoDTO.getIdEvento())
                .orElseThrow(() -> new RuntimeException("Evento no encontrado"));

        Certificado certificado = new Certificado();
        certificado.setTipoCertificado(certificadoDTO.getTipoCertificado());
        certificado.setCodigoValidacion(certificadoDTO.getCodigoValidacion());
        certificado.setFechaEmision(LocalDateTime.now());
        certificado.setUsuario(usuario);
        certificado.setEvento(evento);

        _certificadoRepository.save(certificado);
        return certificadoDTO;
    }

    @Override
    public List<CertificadoDTO> listarCertificados() {
        return _certificadoRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public CertificadoDTO actualizarCertificado(CertificadoDTO certificadoDTO) {
        throw new UnsupportedOperationException("Unimplemented method 'actualizarCertificado'");
    }

    @Override
    public String inactivarCertificado(Long idCertificado) {
        throw new UnsupportedOperationException("Unimplemented method 'inactivarCertificado'");
    }

    @Override
    public boolean borrarCertificado(Long idCertificado) {
        throw new UnsupportedOperationException("Unimplemented method 'borrarCertificado'");
    }

    private CertificadoDTO toDTO(Certificado certificado) {
        CertificadoDTO dto = new CertificadoDTO();
        dto.setIdCertificado(certificado.getIdCertificado());
        dto.setTipoCertificado(certificado.getTipoCertificado());
        dto.setCodigoValidacion(certificado.getCodigoValidacion());
        dto.setFechaEmision(certificado.getFechaEmision());
        dto.setIdUsuario(certificado.getUsuario().getIdUsuario());
        dto.setIdEvento(certificado.getEvento().getIdEvento());
        return dto;
    }
}
