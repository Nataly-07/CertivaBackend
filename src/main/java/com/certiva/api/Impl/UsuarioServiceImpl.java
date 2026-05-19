package com.certiva.api.Impl;

import java.time.LocalDateTime;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.certiva.api.DTO.Usuario.CrearUsuarioDTO;
import com.certiva.api.DTO.UsuarioDTO;
import com.certiva.api.Entity.Rol;
import com.certiva.api.Entity.TipoDocumento;
import com.certiva.api.Entity.Usuario;
import com.certiva.api.Repository.RolRepository;
import com.certiva.api.Repository.TipoDocumentoRepository;
import com.certiva.api.Repository.UsuarioRepository;
import com.certiva.api.Service.UsuarioService;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository _usuarioRepository;
    private final RolRepository _rolRepository;
    private final TipoDocumentoRepository _tipoDocumentoRepository;
    private final PasswordEncoder _passwordEncoder;
    private final ModelMapper _modelMapper;

    public UsuarioServiceImpl(
            UsuarioRepository usuarioRepository,
            RolRepository rolRepository,
            TipoDocumentoRepository tipoDocumentoRepository,
            PasswordEncoder passwordEncoder,
            ModelMapper modelMapper) {
        this._usuarioRepository = usuarioRepository;
        this._rolRepository = rolRepository;
        this._tipoDocumentoRepository = tipoDocumentoRepository;
        this._passwordEncoder = passwordEncoder;
        this._modelMapper = modelMapper;
    }

    @Override
    public CrearUsuarioDTO crearUsuario(CrearUsuarioDTO usuarioDTO) {
        return guardarUsuario(usuarioDTO);
    }    

    @Override
    public List<UsuarioDTO> listarUsuarios() {
        return _usuarioRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public UsuarioDTO actualizarUsuario(UsuarioDTO usuarioDTO) {
        throw new UnsupportedOperationException("Unimplemented method 'actualizarUsuario'");
    }

    @Override
    public String inactivarUsuario(Long idUsuario) {
        throw new UnsupportedOperationException("Unimplemented method 'inactivarUsuario'");
    }

    @Override
    public boolean borrarUsuario(Long idUsuario) {
        throw new UnsupportedOperationException("Unimplemented method 'borrarUsuario'");
    }

    private CrearUsuarioDTO guardarUsuario(CrearUsuarioDTO usuarioDTO) {
        Rol rol = _rolRepository.findById(usuarioDTO.getIdRol())
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));
        TipoDocumento tipoDocumento = _tipoDocumentoRepository.findById(usuarioDTO.getIdTipoDocumento())
                .orElseThrow(() -> new RuntimeException("Tipo de documento no encontrado"));

        Usuario usuario = new Usuario();
        usuario.setNombres(usuarioDTO.getNombres());
        usuario.setApellidos(usuarioDTO.getApellidos());
        usuario.setNumeroDocumento(usuarioDTO.getNumeroDocumento());
        usuario.setCorreo(usuarioDTO.getCorreo());
        /* usuario.setContraseña(usuarioDTO.getContraseña()); */
        usuario.setContraseña(_passwordEncoder.encode(usuarioDTO.getContraseña()));
        usuario.setEstado(true);
        usuario.setFechaRegistro(LocalDateTime.now());
        usuario.setRol(rol);
        usuario.setTipoDocumento(tipoDocumento);

        _usuarioRepository.save(usuario);
        return usuarioDTO;
    }

    private UsuarioDTO toDTO(Usuario usuario) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setIdUsuario(usuario.getIdUsuario());
        dto.setNombres(usuario.getNombres());
        dto.setApellidos(usuario.getApellidos());
        dto.setNumeroDocumento(usuario.getNumeroDocumento());
        dto.setCorreo(usuario.getCorreo());
        dto.setEstado(usuario.getEstado());
        dto.setFechaRegistro(usuario.getFechaRegistro());
        dto.setIdTipoDocumento(usuario.getTipoDocumento().getIdTipoDocumento());
        dto.setIdRol(usuario.getRol().getIdRol());
        return dto;
    }

    private UsuarioDTO mapearUsuarioDTO(Usuario usuario) {

        UsuarioDTO dto = _modelMapper.map(usuario, UsuarioDTO.class);

        dto.setIdTipoDocumento(usuario.getTipoDocumento().getIdTipoDocumento());

        dto.setIdRol(usuario.getRol().getIdRol());

        return dto;
    }
}

