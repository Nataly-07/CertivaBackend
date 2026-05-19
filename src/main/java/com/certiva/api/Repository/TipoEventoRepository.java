package com.certiva.api.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.certiva.api.Entity.TipoEvento;

public interface TipoEventoRepository extends JpaRepository<TipoEvento, Long> {

}
