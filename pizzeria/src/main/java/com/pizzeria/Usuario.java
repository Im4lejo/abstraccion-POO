package com.pizzeria;

public class Usuario {
    String nombre; 
    int id;
    String edad;
    int telefono;
    String  correo;
    String metodoPago;
    String direccion;
    public static void hacerPedidoApp(){
        System.out.println("realizar pedido por medio de la app");
    }
    public static void hacerPedidoTel(){
        System.out.println("realiar pedido por medio de llamada telefonica");
    }
    public static void crearPedido(){
        System.out.println("crear pedido ");
    }
    public static void cancelarPedido(){
        System.out.println("cancelar pedido ");
    }
    public static void productosDisponibles(){
        System.out.println("ver productos disponibles");
    }
    public static void elegirProducto(){
        System.out.println("seleccionar productos");
    }
}
