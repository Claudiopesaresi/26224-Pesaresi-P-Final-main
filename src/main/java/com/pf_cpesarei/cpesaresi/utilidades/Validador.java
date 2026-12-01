package com.pf_cpesarei.cpesaresi.utilidades;

import com.pf_cpesarei.cpesaresi.excepciones.StockInsuficienteException;
import com.pf_cpesarei.cpesaresi.modelos.Categoria;
import java.math.BigDecimal;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.function.Function;

public class Validador {

    // Validaciones de datos del producto
    // Estos métodos lanzan una excepción si el dato es inválido;
    // si terminan sin lanzarla, el dato es válido.

    public static void validarNombre(String nombre) {
        // Un nombre nulo o vacío no representa un producto válido
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
    }

    public static void validarPrecio(BigDecimal precio) {
        if (precio == null) {
            throw new IllegalArgumentException("El precio es obligatorio.");
        }
        // compareTo devuelve un número negativo si precio es menor que cero
        if (precio.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
    }

    public static void validarStock(int stock) {
        if (stock < 0) {
            throw new StockInsuficienteException("El stock no puede ser negativo.");
        }
    }

    public static void validarCategoria(String categoria) {
        if (categoria == null || categoria.isBlank()) {
            throw new IllegalArgumentException("La categoria no puede estar vacia.");
        }
    }

    // La categoría ahora es una entidad: el cliente la envía como { "id": 1 }
    public static void validarCategoria(Categoria categoria) {
        if (categoria == null) {
            throw new IllegalArgumentException("La categoría es obligatoria.");
        }
    }

    public static int leerEntero(Scanner sc, String mensaje) {
        return leer(sc, mensaje, Scanner::nextInt, "Debe ingresar un número entero.Intente nuevamente.");
    }

    public static double leerDouble(Scanner sc, String mensaje) {
        return leer(sc, mensaje, Scanner::nextDouble, "Debe ingresar un número decimal.(coma o punto");
    }

    public static String leerTexto(Scanner sc, String mensaje) {
        System.out.println(mensaje);
        return sc.nextLine();
    }



    private static <T> T leer(Scanner sc, String mensaje, Function<Scanner, T> lector, String error) {
        while (true) {
            System.out.println(mensaje);
            try {
                T valor = lector.apply(sc);
                sc.nextLine(); 
                return valor;
            } catch (InputMismatchException e) {
                System.out.println(error);
                sc.nextLine(); 
            }
        }
    }
}
