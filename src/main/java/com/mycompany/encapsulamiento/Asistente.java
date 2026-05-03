/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.encapsulamiento;

/**
 *
 * @author Diego
 */
public class Asistente {
    
    private String tipoDocumento;
    private String numeroDocumento;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String nombre;
    private String celular;
    private String correo;
    private int edad;

   
    public void mostrarDatos() {
        System.out.println("Asistente: " + nombre + " " + apellidoPaterno);
        System.out.println("Documento: " + tipoDocumento + " " + numeroDocumento);
        System.out.println("Edad: " + edad);
        System.out.println("Categoria: " + categorizarPersona());
    }

  
    public String categorizarPersona() {
        if (edad >= 0) {
            if (edad <= 10) {
                return "niño";
            }
        }
        if (edad >= 11) {
            if (edad <= 17) {
                return "adolescente";
            }
        }
        if (edad >= 18) {
            return "adulto";
        }
        return "error";
    }

 
    public void setTipoDocumento(String t) {
        if (t == "DNI") {
            tipoDocumento = t;
        }
        if (t == "carnet de extranjería") {
            tipoDocumento = t;
        }
    }

   
    public void setNumeroDocumento(String n) {
        numeroDocumento = n;
    }

    public void setEdad(int e) {
       
        if (e >= 0) {
            if (e <= 100) {
                edad = e;
            }
        }
    }

   
    public void setNombre(String n) { 
        nombre = n; 
    }
    public void setApellidoPaterno(String ap) { 
        apellidoPaterno = ap; 
    }
    public void setApellidoMaterno(String am) { 
        apellidoMaterno = am; 
    }
    public void setCelular(String c) { 
        celular = c; 
    }
    public void setCorreo(String cor) { 
        correo = cor; 
    }
}