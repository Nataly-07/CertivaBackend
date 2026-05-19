package com.certiva.api.Service;

import java.util.List;

import com.certiva.api.DTO.Usuario.CrearUsuarioDTO;
import com.certiva.api.DTO.UsuarioDTO;

public interface UsuarioService {

    CrearUsuarioDTO crearUsuario(CrearUsuarioDTO usuarioDTO);

    List<UsuarioDTO> listarUsuarios();

    UsuarioDTO actualizarUsuario(UsuarioDTO usuarioDTO);

    String inactivarUsuario(Long idUsuario);

    boolean borrarUsuario(Long idUsuario);
}
