package com.pf_cpesarei.cpesaresi.controladores;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pf_cpesarei.cpesaresi.modelos.Categoria;
import com.pf_cpesarei.cpesaresi.servicios.CategoriaService;

@RestController
@RequestMapping("/categorias")
public class CategoriaControlador {

    private final CategoriaService categoriaService;

    public CategoriaControlador(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    // GET /categorias -> devuelve la lista de categorías ([{id, nombre}, ...])
    // Si no hay categorías devuelve [] con código 200.
    @GetMapping
    public ResponseEntity<List<Categoria>> listar() {
        return ResponseEntity.ok(categoriaService.listarTodas()); // 200
    }
}
