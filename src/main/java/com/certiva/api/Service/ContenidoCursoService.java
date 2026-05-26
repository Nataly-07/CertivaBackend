package com.certiva.api.Service;

import java.util.List;

import com.certiva.api.DTO.ContenidoCursoDTO;
import com.certiva.api.DTO.ContenidoCurso.CrearContenidoCursoDTO;

public interface ContenidoCursoService {

    CrearContenidoCursoDTO crearContenidoCurso(CrearContenidoCursoDTO contenidoCursoDTO);

    List<ContenidoCursoDTO> listarContenidosCurso();

    ContenidoCursoDTO actualizarContenidoCurso(ContenidoCursoDTO contenidoCursoDTO);

    String inactivarContenidoCurso(Long idContenido);

    boolean borrarContenidoCurso(Long idContenido);
}
