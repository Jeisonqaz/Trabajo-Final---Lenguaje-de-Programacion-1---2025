/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.supermercadoapp.supermarket.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author Jeison Quintero
 */
public class RegistroVenta {

    private final String codigo;
    private final String idVenta;
    private final LocalDateTime fechaVenta;
    private final String nombreProducto;
    private final int cantidadVendida;
    private final double precioUnitario;
    private final double totalVenta;

    public RegistroVenta(String codigo, String idVenta, String nombreProducto,
            int cantidadVendida, double precioUnitario) {
        this.codigo = codigo;
        this.idVenta = idVenta;
        this.fechaVenta = LocalDateTime.now();
        this.nombreProducto = nombreProducto;
        this.cantidadVendida = cantidadVendida;
        this.precioUnitario = precioUnitario;
        this.totalVenta = cantidadVendida * precioUnitario;
    }

    // Getters
    public String getCodigo() {
        return codigo;
    }

    public String getIdVenta() {
        return idVenta;
    }

    public LocalDateTime getFechaVenta() {
        return fechaVenta;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public int getCantidadVendida() {
        return cantidadVendida;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public double getTotalVenta() {
        return totalVenta;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return String.format("ID: %s | Producto: %s | Cantidad: %d | Precio Unit: $%.2f | Total: $%.2f | Fecha: %s",
                idVenta, nombreProducto, cantidadVendida, precioUnitario, totalVenta, fechaVenta.format(formatter));
    }
}
