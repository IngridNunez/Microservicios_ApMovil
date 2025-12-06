package com.Usuario_Backend.Usuario_Backend.Service;

import com.Usuario_Backend.Usuario_Backend.Model.UsuarioModel;
import com.Usuario_Backend.Usuario_Backend.Repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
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
        // si el cliente envía id: no permitir crear con id existente
        if (usuario.getId() != null && repositorio.existsById(usuario.getId())) {
            throw new IllegalArgumentException("ID ya existe");
        }
        // comprobar correo duplicado
        if (usuario.getCorreo() != null && repositorio.existsByCorreo(usuario.getCorreo())) {
            throw new IllegalArgumentException("Correo ya registrado");
        }
        return repositorio.save(usuario);
    }

    @Transactional
    public UsuarioModel actualizarUsuario(Long id, UsuarioModel cambios) {
        // comportamiento sencillo: si existe, aplicar cambios parciales y guardar;
        // si no existe, asignar id y guardar (equivalente al comportamiento del controller)
        if (!repositorio.existsById(id)) {
            cambios.setId(id);
            return repositorio.save(cambios);
        }

        UsuarioModel existente = repositorio.findById(id).get();

        if (cambios.getNombre() != null) existente.setNombre(cambios.getNombre());
        if (cambios.getCorreo() != null) existente.setCorreo(cambios.getCorreo());
        if (cambios.getDireccion() != null) existente.setDireccion(cambios.getDireccion());
        if (cambios.getClave() != null) existente.setClave(cambios.getClave());
        if (cambios.getImagenUri() != null) existente.setImagenUri(cambios.getImagenUri());

        return repositorio.save(existente);
    }

    @Transactional
    public void eliminarUsuario(Long id) {
        // sin validaciones adicionales; delega en el repositorio
        repositorio.deleteById(id);
    }
}




