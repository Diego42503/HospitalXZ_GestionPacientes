package app;

import controlador.ControladorPaciente;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ControladorPaciente ctrl = new ControladorPaciente();
        boolean activo = true;

        while (activo) {
            System.out.println(" HOSPITAL X Y Z - MENÚ");
            System.out.println("1. Registrar paciente");
            System.out.println("2. Listar pacientes");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");

            String opcion = sc.nextLine().trim();

            switch (opcion) {
                case "1" -> ctrl.agregarPaciente(sc);
                case "2" -> ctrl.listarPacientes();
                case "3" -> {
                    activo = false;
                    System.out.println(" Saliendo del sistema...");
                }
                default -> System.out.println(" Opción no válida.\n");
            }
        }
        sc.close();
    }
}