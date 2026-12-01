package com.pf_cpesarei.cpesaresi.excepciones;

public class ProductoNoEncontradoException extends RuntimeException {
    public ProductoNoEncontradoException(String mensaje){
        super(mensaje);
    }
}
