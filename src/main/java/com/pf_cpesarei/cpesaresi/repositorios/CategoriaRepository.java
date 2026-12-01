package com.pf_cpesarei.cpesaresi.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pf_cpesarei.cpesaresi.modelos.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
}
