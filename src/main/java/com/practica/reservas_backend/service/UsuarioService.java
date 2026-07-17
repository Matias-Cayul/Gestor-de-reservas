package com.practica.reservas_backend.service;

import com.practica.reservas_backend.dto.LoginRequest;
import com.practica.reservas_backend.dto.TokenResponse;
import com.practica.reservas_backend.dto.UsuarioRequest;
import com.practica.reservas_backend.exception.ContrasenaInvalidaException;
import com.practica.reservas_backend.exception.UsuarioNoEncontradoException;
import com.practica.reservas_backend.exception.UsuarioYaExisteException;
import com.practica.reservas_backend.model.RolUsuarioModel;
import com.practica.reservas_backend.model.UsuarioModel;
import com.practica.reservas_backend.repository.UsuarioRepository;
import com.practica.reservas_backend.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public TokenResponse registro(UsuarioRequest request){
        // validamos que el usuario no este registrado
        if(usuarioRepository.existsByEmail(request.getEmail())){
            throw new UsuarioYaExisteException("El email ya esta asociado a una cuenta");
        }

        // Creamos un usuario
        UsuarioModel user = UsuarioModel.builder()
                .nombre(request.getNombre())
                .apellido(request.getApellido())
                .telefono(request.getTelefono())
                .email(request.getEmail())
                .contrasena(passwordEncoder.encode(request.getContrasena()))
                .roles(new ArrayList<>())
                .build();

        // Creamos el rol usuario
        RolUsuarioModel rol = RolUsuarioModel.builder()
                .nombreRol("USER")
                .usuario(user)
                .build();


        user.getRoles().add(rol);
        UsuarioModel userSaved = usuarioRepository.save(user);

        // Convertimos los roles a string
        List<String> roles = new ArrayList<>();
        roles.add("USER");

        // Generamos un token
        String token = jwtService.generarToken(userSaved.getEmail(), userSaved.getId(), roles);

        return TokenResponse.builder()
                .subject(userSaved.getEmail())
                .token(token)
                .build();

    }


    public TokenResponse login(LoginRequest request){
        // Validamos que existe el usuario
        UsuarioModel user = usuarioRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UsuarioNoEncontradoException("El email o contraseña es incorrecto"));

        // Validamos que la contraseña coincida
        boolean coincide = passwordEncoder.matches(request.getContrasena(), user.getContrasena());

        if(!coincide){
            throw new ContrasenaInvalidaException("El email o contraseña es incorrecto");
        }

        // Transformamos los roles a String
        List<String> roles = new ArrayList<>();
        for (RolUsuarioModel rol: user.getRoles()){
            roles.add(rol.getNombreRol());
        }

        // Contruccion del token
        String token = jwtService.generarToken(user.getEmail(), user.getId(), roles);

        return TokenResponse.builder()
                .subject(user.getEmail())
                .token(token)
                .build();
    }
}
