package com.Usuario_Backend.Usuario_Backend.Repository;

import com.Usuario_Backend.Usuario_Backend.Model.UsuarioModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioModel, Long> {
    Optional<UsuarioModel> findByCorreo(String correo);
    boolean existsByCorreo(String correo);
}
