/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.supermercadoapp.supermarket.model;

import java.util.Objects;

/**
 *
 * @author Jeison Quinter
 */
public class Producto {

    private final String codigo;
    private final String nombre;
    private final double precio;
    private final String descripcion;
    private int cantidad;

    public Producto(String codigo, String nombre, double precio, String descripcion, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
    }

    // Getters
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getCantidad() {
        return cantidad;
    }

    // Setters
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public boolean tieneSuficienteStock(int cantidadSolicitada) {
        return this.cantidad >= cantidadSolicitada;
    }

    public void reducirStock(int cantidadVendida) {
        this.cantidad -= cantidadVendida;
    }

    public boolean sinStock() {
        return this.cantidad == 0;
    }

    @Override
    public String toString() {
        return String.format("Codigo: %s | Nombre: %s | Precio: $%.2f | Stock: %d | Descripcion: %s",
                codigo, nombre, precio, cantidad, descripcion);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Producto producto = (Producto) obj;
        return Objects.equals(codigo, producto.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }
}
