package controlador;

import modelo.Paciente;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ControladorPaciente {
    // Lista que guardará todos los objetos Paciente
    private List<Paciente> pacientes = new ArrayList<>();

    // MÉTODO PARA AGREGAR (usa Scanner y try/catch)
    public void agregarPaciente(Scanner sc) {
        try {
            System.out.print(" ID Documento: ");
            String id = sc.nextLine();
            System.out.print(" Nombre completo: ");
            String nombre = sc.nextLine();
            System.out.print(" Tipo de sangre: ");
            String sangre = sc.nextLine();
            System.out.print(" Teléfono (9 dígitos): ");
            String tel = sc.nextLine();
            System.out.print(" Alergias (o Enter para ninguna): ");
            String aler = sc.nextLine();

            // Aquí se crea el objeto. Si un setter falla, salta al catch
            Paciente nuevo = new Paciente(id, nombre, sangre, tel, aler);
            pacientes.add(nuevo);
            System.out.println(" Paciente registrado correctamente.\n");
        } catch (IllegalArgumentException e) {
            // Atrapa tus validaciones y evita que el programa se cierre
            System.err.println(e.getMessage() + " Inténtalo de nuevo.\n");
        } catch (Exception e) {
            System.err.println(" Error inesperado: " + e.getMessage() + "\n");
        }
    }

    // MÉTODO PARA LISTAR
    public void listarPacientes() {
        if (pacientes.isEmpty()) {
            System.out.println(" No hay pacientes registrados.\n");
            return;
        }
        System.out.println(" REGISTRO DE PACIENTES:");
        for (Paciente p : pacientes) {
            System.out.println(p);
            System.out.println("---");
        }
        System.out.println();
    }
}