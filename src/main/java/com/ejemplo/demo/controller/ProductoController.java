package com.ejemplo.demo.controller;

import com.ejemplo.demo.model.Producto;
import com.ejemplo.demo.repository.ProductoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoRepository repo;

    public ProductoController(ProductoRepository repo) {
        this.repo = repo;
    }

    // CREATE
    @PostMapping
    public Producto guardar(@RequestBody Producto producto) {
        return repo.save(producto);
    }

    // READ ALL
    @GetMapping
    public List<Producto> listar() {
        return repo.findAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Producto obtener(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Producto actualizar(@PathVariable Long id, @RequestBody Producto p) {
        Producto existente = repo.findById(id).orElse(null);
        if (existente != null) {
            existente.setNombre(p.getNombre());
            existente.setPrecio(p.getPrecio());
            return repo.save(existente);
        }
        return null;
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
