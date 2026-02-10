package com.biblioteca;

public class Usuario {
    String nombre; 
    int id;
    String edad;
    int telefono;
    String  correo;
    public static void realizarPrestamo(){
        System.out.println("realizar prestamo");
    }
    public static void devolverLibro(){
        System.out.println("devolver libro");
    }
    public static void consultarHistorial(){
        System.out.println("Consultar historial de prestamos");
    }
}
