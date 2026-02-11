import java.util.ArrayList; // Necesario para los ArrayList de la imagen
import java.util.Scanner;   // Necesario para leer lo que escribe el usuario

public class Main {

    // --- PARTE 1: ESTRUCTURA DE DATOS (Lado izquierdo de la imagen) ---
    // Definimos las listas estáticas para que sean accesibles desde cualquier método
    static ArrayList<String> nombres = new ArrayList<>();
    static ArrayList<Double> promedios = new ArrayList<>();

    // Herramienta para leer del teclado
    static Scanner scanner = new Scanner(System.in);

    // --- PARTE 2: ESQUELETO DE FLUJO DE CONTROL (Lado derecho de la imagen) ---
    public static void main(String[] args) {
        int opcion;

        do {
            // 1. Mostrar menú y obtener la opción
            opcion = mostrarMenu();

            // 2. Switch para decidir qué hacer (Sintaxis moderna de Java)
            switch (opcion) {
                case 1 -> agregarEstudiante();
                case 2 -> verEstudiantes();
                case 0 -> salir();
                default -> System.out.println("Opción no reconocida, intenta de nuevo.");
            }

        } while (opcion != 0); // El ciclo se repite mientras no sea 0
    }

    // --- MÉTODOS AUXILIARES (Las flechas de la derecha) ---

    // Método que muestra las opciones y retorna un int (entero)
    public static int mostrarMenu() {
        System.out.println("\n--- MENÚ SISTEMA DE ESTUDIANTES ---");
        System.out.println("1. Agregar Estudiante");
        System.out.println("2. Ver Estudiantes");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");

        // Validamos que el usuario ingrese un número
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1; // Retorna un valor inválido si no escriben un número
        }
    }

    public static void agregarEstudiante() {
        System.out.println("\n--- AGREGAR ---");
        System.out.print("Ingresa el nombre del estudiante: ");
        String nombre = scanner.nextLine();

        System.out.print("Ingresa el promedio: ");
        try {
            double promedio = Double.parseDouble(scanner.nextLine());

            // Aquí es donde guardamos en las Estructuras de Datos
            nombres.add(nombre);
            promedios.add(promedio);
            System.out.println("¡Estudiante guardado!");

        } catch (NumberFormatException e) {
            System.out.println("Error: Debes ingresar un número válido para el promedio.");
        }
    }

    public static void verEstudiantes() {
        System.out.println("\n--- LISTA DE CLASE ---");
        if (nombres.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
        } else {
            // Recorremos los arreglos paralelos
            for (int i = 0; i < nombres.size(); i++) {
                System.out.println("Estudiante: " + nombres.get(i) + " | Promedio: " + promedios.get(i));
            }
        }
    }

    public static void salir() {
        System.out.println("Cerrando sistema... ¡Adiós!");
    }
}