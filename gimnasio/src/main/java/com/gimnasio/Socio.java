package com.gimnasio;

public class Socio {
    String nombre; 
    int id;
    String edad;
    int telefono;
    String  correo;
    String metodoPago;
    public static void adquirirMembresia(){
        System.out.println("adquirir membresia gym");
    }
    public static void verClasesDirigidas(){
        System.out.println("ver clases dirigidas disponibles");
    }
    public static void inscribirClase(){
        System.out.println("inscribirse a clases dirigidas");
    }
    public static void renovarMembresia(){
        System.out.println("renovar membresias ");
    }
}
