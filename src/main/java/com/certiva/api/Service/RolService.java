package com.certiva.api.Service;

import java.util.List;

import com.certiva.api.DTO.Rol.CrearRolDTO;
import com.certiva.api.DTO.Rol.RolDTO;

public interface RolService {

    CrearRolDTO crearRol(CrearRolDTO rol);

    List<RolDTO> listarRoles();

    RolDTO actualizarRol (RolDTO rol);

    String inactivarRol (Long idRol); 

    boolean borrarRol (Long idRol); 

}

