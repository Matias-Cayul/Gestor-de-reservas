package com.practica.reservas_backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioRequest {

    @NotBlank(message = "El atributo 'nombre' es obligatorio1")
    private String nombre;

    @NotBlank(message = "El atributo 'apellido' es obligatorio1")
    private String apellido;

    @NotBlank(message = "El atributo 'telefono' es obligatorio1")
    private String telefono;

    @NotBlank(message = "El atributo 'email' es obligatorio1")
    private String email;

    @NotBlank(message = "El atributo 'contraseña' es obligatorio1")
    private String contrasena;
}
