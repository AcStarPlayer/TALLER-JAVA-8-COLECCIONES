package colecciones;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;

public class Main {

    public static void main(String[] args) {

        // lista tareas
        ArrayList<String> tareas = new ArrayList<>();

        // Agregar tareas
        tareas.add("Estudiar Java");
        tareas.add("Hacer ejercicio");
        tareas.add("Leer documentación");
        tareas.add("Practicar colecciones");

        // Mostrar tareas
        System.out.println("LISTA DE TAREAS");
        mostrarTareas(tareas);

        // Eliminar tarea completa
        tareas.remove("Hacer ejercicio");

        System.out.println("\nTAREA COMPLETADA");

        // Mostrar tareas otra vez
        mostrarTareas(tareas);

        // Mostrar cant de tareas pendientes
        System.out.println("\nTareas pendientes: " + tareas.size());


        HashSet<String> libros = new HashSet<>();

        // agrega libros
        libros.add("Clean Code");
        libros.add("Java Básico");
        libros.add("Estructuras de Datos");
        libros.add("Clean Code");

        // muestra libros
        System.out.println("\nLIBROS DISPONIBLES");

        mostrarLibros(libros);

        // verifica libro
        if (libros.contains("Java Básico")) {
            System.out.println("\nEl libro sí está disponible");
        }

        // total libros
        System.out.println("Cantidad de libros: " + libros.size());

        HashMap<String, Double> trabajadores = new HashMap<>();

        // Agrega trabajadores
        trabajadores.put("Andres", 2500000.0);
        trabajadores.put("Brayan", 3200000.0);
        trabajadores.put("Juliana", 4100000.0);

        // mostrar trabajadores
        System.out.println("\nTRABAJADORES");

        mostrarTrabajadores(trabajadores);

        // actualiza salario
        trabajadores.put("Brayan", 3500000.0);

        System.out.println("\nSALARIO ACTUALIZADO");

        mostrarTrabajadores(trabajadores);

        // calcula promedio
        double suma = 0;

        for (double salario : trabajadores.values()) {
            suma += salario;
        }

        double promedio = suma / trabajadores.size();

        System.out.println("\nPromedio salarial: " + promedio);
    }

    // Metodo mostrar tareas
    public static void mostrarTareas(ArrayList<String> tareas) {

        for (String tarea : tareas) {
            System.out.println("- " + tarea);
        }

    }

    // Metodo mostrar tareas
    public static void mostrarLibros(HashSet<String> libros) {

        for (String libro : libros) {
            System.out.println("- " + libro);
        }

    }

    // Metodo mostrar trabajadores
    public static void mostrarTrabajadores(HashMap<String, Double> trabajadores) {

        for (String nombre : trabajadores.keySet()) {

            System.out.println(
                    nombre + " . $" + trabajadores.get(nombre)
            );

        }

    }

}