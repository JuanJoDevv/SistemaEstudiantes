package datos;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    // --- PARTE 1: ESTRUCTURA DE DATOS (Las listas del tablero) ---
    static ArrayList<String> nombres = new ArrayList<>();
    static ArrayList<Double> promedios = new ArrayList<>();

    // El "oído" del programa
    static Scanner scanner = new Scanner(System.in);

    // --- PARTE 2: EL CEREBRO (Main) ---
    public static void main(String[] args) {
        int opcion = 0;

        System.out.println("🎓 BIENVENIDO AL SISTEMA DE NOTAS 🎓");

        do {
            // Mostramos menú y pedimos opción
            opcion = mostrarMenu();

            // Ejecutamos la acción (Switch del diagrama)
            switch (opcion) {
                case 1 -> agregarEstudiante();
                case 2 -> verEstudiantes();
                case 0 -> salir();
                default -> System.out.println("❌ Opción no válida.");
            }
        } while (opcion != 0); // Repetir hasta que quiera salir
    }

    // --- PARTE 3: LOS MÉTODOS (Las acciones) ---

    public static int mostrarMenu() {
        System.out.println("\n--- MENÚ ---");
        System.out.println("1. Agregar Estudiante");
        System.out.println("2. Ver Lista");
        System.out.println("0. Salir");
        System.out.print("👉 Elige: ");

        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (Exception e) {
            return -1; // Si escriben letras, damos error
        }
    }

    public static void agregarEstudiante() {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Promedio (0-5): ");
        double promedio;
        try {
            promedio = Double.parseDouble(scanner.nextLine());
        } catch (Exception e) {
            System.out.println("⚠️ Error: Solo números.");
            return;
        }

        if (promedio >= 0 && promedio <= 5) {
            nombres.add(nombre);
            promedios.add(promedio);
            System.out.println("✅ Guardado.");
        } else {
            System.out.println("⛔ Nota inválida (0.0 a 5.0).");
        }
    }

    public static void verEstudiantes() {
        System.out.println("\n--- LISTA ---");
        if (nombres.isEmpty()) {
            System.out.println("📭 Está vacía.");
        } else {
            for (int i = 0; i < nombres.size(); i++) {
                System.out.println((i + 1) + ". " + nombres.get(i) + " -> " + promedios.get(i));
            }
        }
    }

    public static void salir() {
        System.out.println("👋 ¡Chao parcero!");
    }
}