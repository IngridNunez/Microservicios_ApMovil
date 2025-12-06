package cl.duoc.productos.controller;

import java.net.URI;
import java.util.List;

import jakarta.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import cl.duoc.productos.model.Producto;
import cl.duoc.productos.service.ProductoService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/productos")
@Validated
public class ProductoController {

    private static final Logger log = LoggerFactory.getLogger(ProductoController.class);

    @Autowired
    private ProductoService servicio;

    @GetMapping
    public ResponseEntity<List<Producto>> getAllProductos() {
        List<Producto> lista = servicio.getAllProductos();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> getProductoById(@PathVariable Integer id) {
        Producto prod = servicio.findById(id);
        if (prod == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(prod);
    }

    @PostMapping
    public ResponseEntity<Producto> createProducto(@Valid @RequestBody Producto p) {
        Producto saved = servicio.saveProducto(p);
        if (saved == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        log.info("Producto creado id={}", saved.getId());
        URI location = (saved.getId() != null) ? URI.create("/api/v1/productos/" + saved.getId()) : null;
        return ResponseEntity.created(location).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> updateProducto(@PathVariable Integer id, @Valid @RequestBody Producto p) {
        Producto updated = servicio.updateProducto(id, p);
        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProducto(@PathVariable Integer id) {
        try {
            servicio.deleteProducto(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException ex) {
            log.warn("Error al eliminar producto id={}: {}", id, ex.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
