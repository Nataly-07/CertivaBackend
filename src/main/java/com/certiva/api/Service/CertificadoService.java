package com.certiva.api.Service;

import java.util.List;

import com.certiva.api.DTO.CertificadoDTO;
import com.certiva.api.DTO.Certificado.CrearCertificadoDTO;

public interface CertificadoService {

    CrearCertificadoDTO crearCertificado(CrearCertificadoDTO certificadoDTO);

    List<CertificadoDTO> listarCertificados();

    CertificadoDTO actualizarCertificado(CertificadoDTO certificadoDTO);

    String inactivarCertificado(Long idCertificado);

    boolean borrarCertificado(Long idCertificado);
}
