package com.Usuario_Backend.Usuario_Backend.Controller;

import com.Usuario_Backend.Usuario_Backend.Model.UsuarioModel;
import com.Usuario_Backend.Usuario_Backend.Repository.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioRepository repositorio;

    public UsuarioController(UsuarioRepository repositorio) {
        this.repositorio = repositorio;
    }

    @GetMapping
    public ResponseEntity<List<UsuarioModel>> obtenerTodos() {
        return ResponseEntity.ok(repositorio.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioModel> obtenerPorId(@PathVariable Long id) {
        return repositorio.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/correo/{correo}")
    public ResponseEntity<UsuarioModel> obtenerPorCorreo(@PathVariable String correo) {
        return repositorio.findByCorreo(correo)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<UsuarioModel> crearUsuario(@Valid @RequestBody UsuarioModel nuevo) {
        // evita excepción por unique constraint y devuelve 409 Conflict
        if (nuevo.getCorreo() != null && repositorio.existsByCorreo(nuevo.getCorreo())) {
            return ResponseEntity.status(409).build();
        }
        UsuarioModel guardado = repositorio.save(nuevo);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(guardado.getId())
                .toUri();
        return ResponseEntity.created(location).body(guardado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioModel> reemplazarUsuario(@PathVariable Long id,
                                                          @RequestBody UsuarioModel cambios) {
        boolean existia = repositorio.existsById(id);
        cambios.setId(id);
        UsuarioModel guardado = repositorio.save(cambios);
        if (existia) {
            return ResponseEntity.ok(guardado);
        } else {
            URI location = URI.create(String.format("/api/usuarios/%d", guardado.getId()));
            return ResponseEntity.created(location).body(guardado);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable Long id) {
        if (!repositorio.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repositorio.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}