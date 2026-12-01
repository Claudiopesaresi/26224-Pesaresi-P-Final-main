package com.pf_cpesarei.cpesaresi.servicios;

import java.util.List;

import org.springframework.stereotype.Service;

import com.pf_cpesarei.cpesaresi.modelos.Categoria;
import com.pf_cpesarei.cpesaresi.repositorios.CategoriaRepository;

@Service
public class CategoriaService {

    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }

    // GET /categorias
    public List<Categoria> listarTodas() {
        return repository.findAll();
    }
}
