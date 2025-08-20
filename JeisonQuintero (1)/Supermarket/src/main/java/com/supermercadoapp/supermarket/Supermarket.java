/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.supermercadoapp.supermarket;

import com.supermercadoapp.supermarket.model.Producto;
import com.supermercadoapp.supermarket.model.RegistroVenta;
import com.supermercadoapp.supermarket.service.SupermercadoService;
import java.util.Scanner;
import java.util.List;
import java.util.Optional;


/**
 *
 * @author Jeison Quintero
 */
public class Supermarket {
    private final SupermercadoService service;
    private final Scanner scanner;
    
    public Supermarket() {
        this.service = new SupermercadoService();
        this.scanner = new Scanner(System.in);
    }
    
    public void iniciar() {
        System.out.println("SISTEMA DE SUPERMERCADO");
        
        while (true) {
            mostrarMenu();
            int opcion = leerOpcion();
            
            switch (opcion) {
                case 1 -> registrarVenta();
                case 2 -> consultarRegistrosVentas();
                case 3 -> mostrarTotalCompra();
                case 4 -> consultarTodosLosProductos();
                case 5 -> consultarProductoEspecifico();
                case 6 -> cargarNuevoProducto();
                case 7 -> actualizarProducto();
                case 8 -> mostrarPromedioVentas();
                case 9 -> mostrarProductoMasVendido();
                case 10 -> mostrarProductoMenosVendido();
                case 11 -> mostrarProductosSinStock();
                case 0 -> {
                    System.out.println("Gracias por usar el sistema. Hasta luego");
                    return;
                }
                
                default -> System.out.println("Opcion no valida. Intente nuevamente.");
            }
            
            System.out.println("\nPresione Enter para continuar...");
            scanner.nextLine();
        }
    }
    
     private void mostrarMenu() {
        System.out.println("MENU PRINCIPAL");
        System.out.println("1.  Registrar venta");
        System.out.println("2.  Consultar registros de ventas");
        System.out.println("3.  Mostrar total de compras");
        System.out.println("4.  Consultar todos los productos");
        System.out.println("5.  Consultar producto especifico");
        System.out.println("6.  Cargar nuevo producto");
        System.out.println("7.  Actualizar producto existente");
        System.out.println("8.  Mostrar promedio de ventas");
        System.out.println("9.  Mostrar producto mas vendido");
        System.out.println("10. Mostrar producto menos vendido");
        System.out.println("11. Mostrar productos sin stock");
        System.out.println("0.  Salir");
        System.out.print("Seleccione una opcion: ");
    }

    private int leerOpcion() {
        try {
            int opcion = Integer.parseInt(scanner.nextLine().trim());
            return opcion;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void registrarVenta() {
        System.out.println("\n REGISTRAR VENTA");
        System.out.print("Ingrese el codigo del producto: ");
        String codigo = scanner.nextLine().trim().toUpperCase();
        
        Optional<Producto> productoOpt = service.consultarProductoPorCodigo(codigo);
        if (productoOpt.isEmpty()) {
            System.out.println("Error: Producto no encontrado.");
            return;
        }
        
        Producto producto = productoOpt.get();
        System.out.println("Producto encontrado: " + producto.getNombre());
        System.out.println("Stock disponible: " + producto.getCantidad());
        System.out.println("Precio: $" + producto.getPrecio());
        
        System.out.print("Ingrese la cantidad a vender: ");
        try {
            int cantidad = Integer.parseInt(scanner.nextLine().trim());
            if (cantidad <= 0) {
                System.out.println("Error: La cantidad debe ser mayor a 0.");
                return;
            }
            
            if (service.registrarVenta(codigo, cantidad)) {
                double total = cantidad * producto.getPrecio();
                System.out.printf("Venta registrada exitosamente! Total: $%.2f%n", total);
            } else {
                System.out.println("Error: Stock insuficiente para la venta.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Cantidad invalida.");
        }
    }

    private void consultarRegistrosVentas() {
        System.out.println("\n REGISTROS DE VENTAS");
        List<RegistroVenta> registros = service.consultarRegistrosVentas();
        
        if (registros.isEmpty()) {
            System.out.println("No hay registros de ventas.");
            return;
        }
        
        registros.forEach(System.out::println);
        System.out.printf("%nTotal de registros: %d%n", registros.size());
    }

    private void mostrarTotalCompra() {
        System.out.println("\n TOTAL DE COMPRAS"); 
        double total = service.calcularTotalCompra();
        System.out.printf("Total acumulado de todas las ventas: $%.2f%n", total);
    }

    private void consultarTodosLosProductos() {
        System.out.println("\n TODOS LOS PRODUCTOS");
        List<Producto> productos = service.consultarTodosLosProductos();
        
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }
        
        productos.forEach(System.out::println);
        System.out.printf("%nTotal de productos: %d%n", productos.size());
    }

    private void consultarProductoEspecifico() {
        System.out.println("\n CONSULTAR PRODUCTO ESPECIFICO");
        System.out.print("Ingrese el codigo del producto: ");
        String codigo = scanner.nextLine().trim().toUpperCase();
        
        service.consultarProductoPorCodigo(codigo)
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("Producto no encontrado.")
                );
    }

    private void cargarNuevoProducto() {
        System.out.println("\n CARGAR NUEVO PRODUCTO");
        System.out.print("Codigo del producto: ");
        String codigo = scanner.nextLine().trim().toUpperCase();
        
        if (service.consultarProductoPorCodigo(codigo).isPresent()) {
            System.out.println("Error: Ya existe un producto con ese codigo.");
            return;
        }
        
        System.out.print("Nombre del producto: ");
        String nombre = scanner.nextLine().trim();
        
        System.out.print("Precio: $");
        try {
            double precio = Double.parseDouble(scanner.nextLine().trim());
            if (precio < 0) {
                System.out.println("Error: El precio no puede ser negativo.");
                return;
            }
            
            System.out.print("Descripcion: ");
            String descripcion = scanner.nextLine().trim();
            
            System.out.print("Cantidad inicial: ");
            int cantidad = Integer.parseInt(scanner.nextLine().trim());
            if (cantidad < 0) {
                System.out.println("Error: La cantidad no puede ser negativa.");
                return;
            }
            
            Producto nuevoProducto = new Producto(codigo, nombre, precio, descripcion, cantidad);
            service.cargarProducto(nuevoProducto);
            System.out.println("¡Producto cargado exitosamente!");
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Datos numericos invalidos.");
        }
    }

    private void actualizarProducto() {
        System.out.println("\n ACTUALIZAR PRODUCTO");
        System.out.print("Codigo del producto a actualizar: ");
        String codigo = scanner.nextLine().trim().toUpperCase();
        
        Optional<Producto> productoOpt = service.consultarProductoPorCodigo(codigo);
        if (productoOpt.isEmpty()) {
            System.out.println("Error: Producto no encontrado.");
            return;
        }
        
        Producto productoActual = productoOpt.get();
        System.out.println("Producto actual: " + productoActual);
        
        System.out.print("Nuevo nombre (actual: " + productoActual.getNombre() + "): ");
        String nuevoNombre = scanner.nextLine().trim();
        if (nuevoNombre.isEmpty()) nuevoNombre = productoActual.getNombre();
        
        System.out.print("Nuevo precio (actual: $" + productoActual.getPrecio() + "): ");
        String precioStr = scanner.nextLine().trim();
        double nuevoPrecio = productoActual.getPrecio();
        if (!precioStr.isEmpty()) {
            try {
                nuevoPrecio = Double.parseDouble(precioStr);
                if (nuevoPrecio < 0) {
                    System.out.println("Error: El precio no puede ser negativo.");
                    return;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Precio invalido.");
                return;
            }
        }
        
        System.out.print("Nueva descripcion (actual: " + productoActual.getDescripcion() + "): ");
        String nuevaDescripcion = scanner.nextLine().trim();
        if (nuevaDescripcion.isEmpty()) nuevaDescripcion = productoActual.getDescripcion();
        
        System.out.print("Nueva cantidad (actual: " + productoActual.getCantidad() + "): ");
        String cantidadStr = scanner.nextLine().trim();
        int nuevaCantidad = productoActual.getCantidad();
        if (!cantidadStr.isEmpty()) {
            try {
                nuevaCantidad = Integer.parseInt(cantidadStr);
                if (nuevaCantidad < 0) {
                    System.out.println("Error: La cantidad no puede ser negativa.");
                    return;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Cantidad invalida.");
                return;
            }
        }
        
        if (service.actualizarProducto(codigo, nuevoNombre, nuevoPrecio, nuevaDescripcion, nuevaCantidad)) {
            System.out.println("¡Producto actualizado exitosamente!");
        } else {
            System.out.println("Error al actualizar el producto.");
        }
    }

    private void mostrarPromedioVentas() {
        System.out.println("\n PROMEDIO DE VENTAS");
        service.mostrarPromedioVentas();
    }

    private void mostrarProductoMasVendido() {
        System.out.println("\n PRODUCTO MAS VENDIDO");
        service.mostrarProductoMasVendido();
    }

    private void mostrarProductoMenosVendido() {
        System.out.println("\n PRODUCTO MENOS VENDIDO");
        service.mostrarProductoMenosVendido();
    }

    private void mostrarProductosSinStock() {
        System.out.println("\n PRODUCTOS SIN STOCK");
        List<Producto> productosSinStock = service.consultarProductosSinStock();
        
        if (productosSinStock.isEmpty()) {
            System.out.println("Todos los productos tienen stock disponible.");
            return;
        }
        
        System.out.println("Productos que requieren reposicion:");
        productosSinStock.forEach(producto -> 
            System.out.printf("- %s (%s)%n", producto.getNombre(), producto.getCodigo())
        );
        System.out.printf("%nTotal de productos sin stock: %d%n", productosSinStock.size());
    }

    public static void main(String[] args) {
        new Supermarket().iniciar();
    }
    
}
