/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.supermercadoapp.supermarket.service;

import com.supermercadoapp.supermarket.model.Producto;
import com.supermercadoapp.supermarket.model.RegistroVenta;
import java.util.*;
import java.util.stream.Collectors;

/**
 *
 * @author Jeison Quintero
 */
public class SupermercadoService {

    private final Map<String, Producto> productos;
    private final List<RegistroVenta> registrosVentas;
    private int contadorVentas;

    public SupermercadoService() {
        this.productos = new HashMap<>();
        this.registrosVentas = new ArrayList<>();
        this.contadorVentas = 1;
        inicializarProductosPredeterminados();
    }

    private void inicializarProductosPredeterminados() {
        cargarProducto(new Producto("P001", "Arroz Diana 500g", 3500, "Arroz blanco premium", 50));
        cargarProducto(new Producto("P002", "Aceite Girasol 1L", 8900, "Aceite de girasol refinado", 30));
        cargarProducto(new Producto("P003", "Leche Entera 1L", 4200, "Leche entera pasteurizada", 25));
        cargarProducto(new Producto("P004", "Pan Tajado", 3800, "Pan integral tajado", 20));
        cargarProducto(new Producto("P005", "Huevos AA x12", 7500, "Huevos frescos tipo AA", 40));
    }

    public boolean registrarVenta(String codigoProducto, int cantidad) {
        return Optional.ofNullable(productos.get(codigoProducto))
                .filter(producto -> producto.tieneSuficienteStock(cantidad))
                .map(producto -> {
                    String idVenta = generarIdVenta();
                    RegistroVenta registro = new RegistroVenta(
                            codigoProducto, idVenta, producto.getNombre(),
                            cantidad, producto.getPrecio()
                    );
                    registrosVentas.add(registro);
                    producto.reducirStock(cantidad);
                    return true;
                })
                .orElse(false);
    }

    private String generarIdVenta() {
        return String.format("V%04d", contadorVentas++);
    }

    public void cargarProducto(Producto producto) {
        productos.put(producto.getCodigo(), producto);
    }

    public boolean actualizarProducto(String codigo, String nuevoNombre, double nuevoPrecio,
            String nuevaDescripcion, int nuevaCantidad) {
        return Optional.ofNullable(productos.get(codigo))
                .map(producto -> {
                    productos.put(codigo, new Producto(codigo, nuevoNombre, nuevoPrecio,
                            nuevaDescripcion, nuevaCantidad));
                    return true;
                })
                .orElse(false);
    }

    public List<RegistroVenta> consultarRegistrosVentas() {
        return new ArrayList<>(registrosVentas);
    }

    public double calcularTotalCompra() {
        return registrosVentas.stream()
                .mapToDouble(RegistroVenta::getTotalVenta)
                .sum();
    }

    public List<Producto> consultarTodosLosProductos() {
        return productos.values().stream()
                .collect(Collectors.toList());
    }

    public Optional<Producto> consultarProductoPorCodigo(String codigo) {
        return Optional.ofNullable(productos.get(codigo));
    }

    public void mostrarPromedioVentas() {
        if (registrosVentas.isEmpty()) {
            System.out.println("No hay registros de ventas para calcular promedios.");
            return;
        }

        double totalVentas = calcularTotalCompra();
        System.out.println("PROMEDIO DE VENTAS");
        System.out.printf("Total de ventas: $%.2f%n", totalVentas);
        System.out.printf("Promedio semanal estimado: $%.2f%n", totalVentas / 4);
        System.out.printf("Promedio mensual estimado: $%.2f%n", totalVentas);
        System.out.printf("Promedio anual estimado: $%.2f%n", totalVentas * 12);
    }

    public void mostrarProductoMasVendido() {
        registrosVentas.stream()
                .collect(Collectors.groupingBy(
                        RegistroVenta::getNombreProducto,
                        Collectors.summingInt(RegistroVenta::getCantidadVendida)
                ))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .ifPresentOrElse(
                        entry -> System.out.printf("Producto mas vendido: %s (Cantidad: %d)%n",
                                entry.getKey(), entry.getValue()),
                        () -> System.out.println("No hay ventas registradas.")
                );
    }

    public void mostrarProductoMenosVendido() {
        registrosVentas.stream()
                .collect(Collectors.groupingBy(
                        RegistroVenta::getNombreProducto,
                        Collectors.summingInt(RegistroVenta::getCantidadVendida)
                ))
                .entrySet().stream()
                .min(Map.Entry.comparingByValue())
                .ifPresentOrElse(
                        entry -> System.out.printf("Producto menos vendido: %s (Cantidad: %d)%n",
                                entry.getKey(), entry.getValue()),
                        () -> System.out.println("No hay ventas registradas.")
                );
    }

    public List<Producto> consultarProductosSinStock() {
        return productos.values().stream()
                .filter(Producto::sinStock)
                .collect(Collectors.toList());
    }
}
