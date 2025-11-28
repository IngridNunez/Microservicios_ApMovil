package com.Usuario_Backend.Usuario_Backend.Controller;

import com.Usuario_Backend.Usuario_Backend.Model.UsuarioModel;
import com.Usuario_Backend.Usuario_Backend.Repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.IanaLinkRelations;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioRepository repositorio;

    public UsuarioController(UsuarioRepository repositorio) {
        this.repositorio = repositorio;
    }

    private EntityModel<UsuarioModel> aModelo(UsuarioModel u) {
        return EntityModel.of(u,
                WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(UsuarioController.class).obtenerPorId(u.getId())).withSelfRel(),
                WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(UsuarioController.class).obtenerTodos()).withRel("usuarios")
        );
    }

    @GetMapping
    public CollectionModel<EntityModel<UsuarioModel>> obtenerTodos() {
        List<EntityModel<UsuarioModel>> usuarios = repositorio.findAll()
                .stream()
                .map(this::aModelo)
                .collect(Collectors.toList());
        return CollectionModel.of(usuarios,
                WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(UsuarioController.class).obtenerTodos()).withSelfRel());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<UsuarioModel>> obtenerPorId(@PathVariable Long id) {
        return repositorio.findById(id)
                .map(u -> ResponseEntity.ok(aModelo(u)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/correo/{correo}")
    public ResponseEntity<EntityModel<UsuarioModel>> obtenerPorCorreo(@PathVariable String correo) {
        return repositorio.findByCorreo(correo)
                .map(u -> ResponseEntity.ok(aModelo(u)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<EntityModel<UsuarioModel>> crearUsuario(@Valid @RequestBody UsuarioModel nuevo) {
        if (repositorio.existsByCorreo(nuevo.getCorreo())) {
            return ResponseEntity.badRequest().build();
        }
        UsuarioModel guardado = repositorio.save(nuevo);
        EntityModel<UsuarioModel> modelo = aModelo(guardado);
        URI location = URI.create(modelo.getRequiredLink(IanaLinkRelations.SELF).getHref());
        return ResponseEntity.created(location).body(modelo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable Long id) {
        return repositorio.findById(id).map(u -> {
            repositorio.deleteById(id);
            return ResponseEntity.noContent().<Void>build();
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }
}