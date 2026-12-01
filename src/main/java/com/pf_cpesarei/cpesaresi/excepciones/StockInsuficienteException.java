package com.pf_cpesarei.cpesaresi.excepciones;

public class StockInsuficienteException extends RuntimeException{
    public StockInsuficienteException (String mensaje){
        super(mensaje);
    }
    
}
