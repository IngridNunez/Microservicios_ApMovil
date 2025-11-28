package com.Usuario_Backend.Usuario_Backend.Service;

import com.Usuario_Backend.Usuario_Backend.Model.UsuarioModel;
import com.Usuario_Backend.Usuario_Backend.Repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository repositorio;

    public UsuarioService(UsuarioRepository repositorio) {
        this.repositorio = repositorio;
    }

    public List<UsuarioModel> obtenerTodos() {
        return repositorio.findAll();
    }

    public Optional<UsuarioModel> obtenerPorId(Long id) {
        return repositorio.findById(id);
    }

    public Optional<UsuarioModel> obtenerPorCorreo(String correo) {
        return repositorio.findByCorreo(correo);
    }

    @Transactional
    public UsuarioModel crearUsuario(UsuarioModel usuario) {
        if (repositorio.existsByCorreo(usuario.getCorreo())) {
            throw new IllegalArgumentException("Correo ya registrado");
        }
        return repositorio.save(usuario);
    }

    @Transactional
    public void eliminarUsuario(Long id) {
        if (!repositorio.existsById(id)) {
            throw new NoSuchElementException("Usuario no encontrado");
        }
        repositorio.deleteById(id);
    }
}
