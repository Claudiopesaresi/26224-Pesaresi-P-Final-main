package com.pf_cpesarei.cpesaresi.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pf_cpesarei.cpesaresi.modelos.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {
}
