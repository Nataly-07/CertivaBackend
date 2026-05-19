package com.certiva.api.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.certiva.api.Entity.Certificado;

public interface CertificadoRepository extends JpaRepository<Certificado, Long> {

}
