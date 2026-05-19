package com.certiva.api.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.certiva.api.Entity.Inscripcion;

public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {

}
