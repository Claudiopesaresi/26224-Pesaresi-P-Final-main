package com.pf_cpesarei.cpesaresi.controladores;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pf_cpesarei.cpesaresi.dto.ProductoConCategoria;
import com.pf_cpesarei.cpesaresi.modelos.Producto;
import com.pf_cpesarei.cpesaresi.servicios.ProductoService;

@RestController 
@RequestMapping ("/productos")
public class ProductoControlador {
    private final ProductoService productoService;

    public ProductoControlador(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public ResponseEntity<List<Producto>> listar() {
        return ResponseEntity.ok(productoService.listarTodos()); // 200
    }

    // GET /productos?nombre=cafe -> búsqueda por nombre (sin distinguir mayúsculas)
    @GetMapping(params = "nombre")
    public ResponseEntity<List<Producto>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(productoService.buscarPorNombre(nombre)); // 200
    }

    // GET /productos/categoria/{categoria} -> productos de esa categoría
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<Producto>> listarPorCategoria(@PathVariable String categoria) {
        return ResponseEntity.ok(productoService.listarPorCategoria(categoria)); // 200
    }

    // GET /productos/valor-inventario -> suma de precio x stock
    @GetMapping("/valor-inventario")
    public ResponseEntity<BigDecimal> valorInventario() {
        return ResponseEntity.ok(productoService.calcularValorInventario()); // 200
    }

    // GET /productos/con-categoria -> productos con el nombre de su categoría
    @GetMapping("/con-categoria")
    public ResponseEntity<List<ProductoConCategoria>> listarConCategoria() {
        return ResponseEntity.ok(productoService.listarConCategoria()); // 200
    }

    // GET /productos/{id} -> un producto (404 si no existe)
    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtener(@PathVariable int id) {
        return ResponseEntity.ok(productoService.obtenerPorId(id)); // 200
    }
    
    // POST /productos -> crea un producto
    @PostMapping
    public ResponseEntity<Producto> crear(@RequestBody Producto p) {
        Producto nuevo = productoService.guardar(p);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo); // 201
    }

    // PUT /productos/{id} -> actualiza un producto
    // @PathVariable indica QUÉ producto; @RequestBody trae los DATOS NUEVOS
    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(@PathVariable int id, @RequestBody Producto datos) {
        return ResponseEntity.ok(productoService.actualizar(id, datos)); // 200
    }

    // DELETE /productos/{id} -> elimina un producto (sin cuerpo en la respuesta)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        productoService.eliminar(id);
        return ResponseEntity.noContent().build(); // 204
    }
    
}
