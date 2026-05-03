/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.encapsulamiento;

/**
 *
 * @author Diego
 */
public class Encapsulamiento{
    public static void main(String[] args) {
     
        Asistente a1 = new Asistente();
        
        a1.setNombre("Diego");
        a1.setApellidoPaterno("Guevara");
        a1.setEdad(23);
        a1.setTipoDocumento("DNI");
        a1.setNumeroDocumento("73381400");
        a1.setCelular("916181454");
        a1.setCorreo("djguev43@gmail.com");

        a1.mostrarDatos();
    }
}