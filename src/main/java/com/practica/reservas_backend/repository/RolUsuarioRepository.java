package com.practica.reservas_backend.repository;

import com.practica.reservas_backend.model.RolUsuarioModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RolUsuarioRepository extends JpaRepository<RolUsuarioModel, Long> {
}
