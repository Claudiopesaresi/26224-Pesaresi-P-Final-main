package com.pf_cpesarei.cpesaresi.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pf_cpesarei.cpesaresi.modelos.LineaPedido;

public interface LineaPedidoRepository extends JpaRepository<LineaPedido, Integer> {

    // Líneas de un pedido: recorre la relación LineaPedido -> pedido -> id
    List<LineaPedido> findByPedidoId(int pedidoId);

    // ¿Algún pedido incluye este producto?
    boolean existsByProductoId(int productoId);
}
