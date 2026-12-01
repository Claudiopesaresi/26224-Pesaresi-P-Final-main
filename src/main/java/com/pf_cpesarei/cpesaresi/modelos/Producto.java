package com.pf_cpesarei.cpesaresi.modelos;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nombre;
    // BigDecimal en lugar de double: es el tipo correcto para dinero y
    // coincide con la columna DECIMAL(38,2) de la base.
    private BigDecimal precio;
    private int stock;

    // Antes la categoría era un String; ahora es una entidad propia (tabla categoria).
    // Muchos productos pueden pertenecer a la misma categoría.
    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    public Producto(String nombre, BigDecimal precio, int stock, Categoria categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
    }

    // Constructor vacío: lo necesita JPA para crear los objetos al leer la base
    public Producto() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    /*
    // Propuesta profesor, me parece mas claro hacerlo como mostrar
    @Override
    public String toString() {
        return "ID: " + id +
                " | " + nombre +
                " | $" + precio +
                " | Stock: " + stock +
                " | Categoría: " + categoria;
    }
    */

    public void mostrar() {
        String nombreCategoria = (categoria != null) ? categoria.getNombre() : "sin categoría";
        System.out.println("ID: " + id +
                " > " + nombre +
                " : $" + precio +
                " : Stock: " + stock +
                " : Categoría: " + nombreCategoria);
    }
}
