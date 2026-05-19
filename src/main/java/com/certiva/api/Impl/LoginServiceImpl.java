package com.certiva.api.Impl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.certiva.api.DTO.LoginDTO;
import com.certiva.api.DTO.LoginResponseDTO;
import com.certiva.api.Entity.Usuario;
import com.certiva.api.Repository.UsuarioRepository;
import com.certiva.api.Service.LoginService;

@Service
public class LoginServiceImpl implements LoginService {

    private final UsuarioRepository _usuarioRepository;
    private final PasswordEncoder _passwordEncoder;

    public LoginServiceImpl(
        UsuarioRepository usuarioRepository, 
        PasswordEncoder passwordEncoder) {
        this._usuarioRepository = usuarioRepository;
        this._passwordEncoder = passwordEncoder;
    }
  
    @Override
    public LoginResponseDTO login(LoginDTO loginDTO) {
            
        Usuario usuario = _usuarioRepository
                .findByCorreo(loginDTO.getCorreo())
                .orElseThrow(() -> new RuntimeException("Correo incorrecto"));


        boolean passwordCorrecta = _passwordEncoder.matches(
            loginDTO.getContraseña(),
            usuario.getContraseña());
            
       /*  if (!usuario.getContraseña().equals(loginDTO.getContraseña())) {
            throw new RuntimeException("Contraseña incorrecta");
        } */

            if (!passwordCorrecta ){
                throw new RuntimeException("Contraseña Incorrecta");
            }

        return new LoginResponseDTO(
            usuario.getIdUsuario(),
            usuario.getNombres(),
            usuario.getCorreo(),
            usuario.getRol().getNombre()
        );
    }
}
