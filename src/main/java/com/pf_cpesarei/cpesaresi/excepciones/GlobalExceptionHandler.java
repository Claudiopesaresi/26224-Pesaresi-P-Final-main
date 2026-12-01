package com.pf_cpesarei.cpesaresi.excepciones;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Manejo centralizado de errores.
 *
 * El servicio lanza excepciones y el controlador no las captura. Si una
 * excepción llega sin atender hasta Spring, este responde 500 (falló el
 * servidor). Pero casi todos estos casos son errores del CLIENTE, y para eso
 * corresponden códigos 4xx.
 *
 * - @RestControllerAdvice: esta clase intercepta las excepciones de TODOS los
 *   controladores.
 * - @ExceptionHandler(X.class): método que se ejecuta cuando se lanza X.
 *
 * Así los controladores quedan sin try/catch y el criterio
 * "qué excepción produce qué código HTTP" está en un único lugar.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Producto inexistente -> 404 Not Found
    @ExceptionHandler(ProductoNoEncontradoException.class)
    public ResponseEntity<String> manejarNoEncontrado(ProductoNoEncontradoException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage()); // 404
    }

    // Pedido inexistente -> 404 Not Found
    @ExceptionHandler(PedidoNoEncontradoException.class)
    public ResponseEntity<String> manejarPedidoNoEncontrado(PedidoNoEncontradoException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage()); // 404
    }

    // Stock negativo o insuficiente -> 400 Bad Request
    @ExceptionHandler(StockInsuficienteException.class)
    public ResponseEntity<String> manejarStock(StockInsuficienteException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage()); // 400
    }

    // Datos inválidos (nombre vacío, precio negativo, categoría inexistente,
    // pedido sin productos...) -> 400 Bad Request
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> manejarArgumentoInvalido(IllegalArgumentException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage()); // 400
    }

    // Nombre de producto repetido -> 409 Conflict
    // (los datos son válidos, pero chocan con lo que ya existe)
    @ExceptionHandler(ProductoDuplicadoException.class)
    public ResponseEntity<String> manejarDuplicado(ProductoDuplicadoException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage()); // 409
    }

    // Eliminar un producto que figura en pedidos -> 409 Conflict
    @ExceptionHandler(ProductoEnPedidoException.class)
    public ResponseEntity<String> manejarProductoEnPedido(ProductoEnPedidoException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage()); // 409
    }
}
