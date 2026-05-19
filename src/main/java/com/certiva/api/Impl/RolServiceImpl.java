package com.certiva.api.Impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.certiva.api.DTO.Rol.CrearRolDTO;
import com.certiva.api.DTO.Rol.RolDTO;
import com.certiva.api.Entity.Rol;
import com.certiva.api.Repository.RolRepository;
import com.certiva.api.Service.RolService;

@Service
public class RolServiceImpl implements RolService{
  
    private final RolRepository _rolRepository;
    private final ModelMapper _modelMapper;

    // y depues en el constructor
    public RolServiceImpl(RolRepository rolRepository, ModelMapper modelMapper) {
        this._rolRepository = rolRepository;
        this._modelMapper = modelMapper;
    }

    @Override
    public CrearRolDTO crearRol(CrearRolDTO rolDTO) {
        Rol rol = _modelMapper.map(rolDTO, Rol.class);
        rol = _rolRepository.save(rol);
        return _modelMapper.map(rol, CrearRolDTO.class); 
    }

    @Override
    public List<RolDTO> listarRoles() {
        List<Rol> listadoRoles = _rolRepository.findAll(); // Obtener todos los roles
        return listadoRoles.stream()
                        .map(rol -> _modelMapper.map(rol, RolDTO.class)) // Mapear cada Rol a RolDTO
                        .toList(); // Convertir Stream a List
    }

    @Override
    public RolDTO actualizarRol(RolDTO rol) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizarRol'");
    }

    @Override
    public String inactivarRol(Long idRol) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'inactivarRol'");
    }

    @Override
    public boolean borrarRol(Long idRol) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'borrarRol'");
    }
}
