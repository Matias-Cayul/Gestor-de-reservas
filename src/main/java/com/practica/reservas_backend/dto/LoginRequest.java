package com.practica.reservas_backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginRequest {
    @NotBlank(message = "El atributo 'email' es obligatorio")
    private String email;

    @NotBlank(message = "El atributo 'contrasena' es obligatorio")
    private String contrasena;
}
