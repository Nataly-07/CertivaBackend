package com.certiva.api.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.certiva.api.Entity.Evento;

public interface EventoRepository extends JpaRepository<Evento, Long> {

}
