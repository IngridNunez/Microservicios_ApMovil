package cl.duoc.productos.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.duoc.productos.model.Producto;
import cl.duoc.productos.repository.ProductoRepository;


@Service
public class ProductoService {

    private static final Logger log = LoggerFactory.getLogger(ProductoService.class);

    @Autowired
    private ProductoRepository repository;

    public List<Producto> getAllProductos() {
        return repository.findAll();
    }

    public Producto saveProducto(Producto p) {
        return repository.save(p);
    }

    public Producto findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public Producto updateProducto(Integer id, Producto p) {
        if (!repository.existsById(id)) {
            log.warn("Intento de actualizar producto inexistente id={}", id);
            return null;
        }
        p.setId(id);
        return repository.save(p);
    }

    public void deleteProducto(Integer id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Producto no encontrado id=" + id);
        }
        repository.deleteById(id);
    }
}
