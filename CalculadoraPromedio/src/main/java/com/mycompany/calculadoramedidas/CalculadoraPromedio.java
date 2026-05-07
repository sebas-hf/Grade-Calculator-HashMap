package com.mycompany.calculadoramedidas;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Ejercicio de Colecciones - Uso de HashMap
 * @author Antony Hidalgo
 */
public class CalculadoraPromedio {

    public static void main(String[] args) {
        HashMap<String, Double> notas = new HashMap<>();
        Scanner escaner = new Scanner(System.in);

        String asignatura;
        double notaInput = 0;
        int opcion;

        System.out.println("****************************************");
        System.out.println("** Calculadora de Notas por Asignatura **");
        System.out.println("****************************************\n");

        // Uso del put()
        do {
            System.out.println("Introduce el nombre de la asignatura (o 'fin' para terminar):");
            asignatura = escaner.nextLine();

            if (!asignatura.equalsIgnoreCase("fin")) {
                System.out.println("Ingresa la nota para " + asignatura + " (1-10):");

                notaInput = escaner.nextDouble();
                escaner.nextLine(); 

                while (notaInput < 1 || notaInput > 10) {
                    System.out.println("Nota fuera de rango, reingresa (1-10):");
                    notaInput = escaner.nextDouble();
                    escaner.nextLine();
                }

                notas.put(asignatura, notaInput);
                System.out.println("-> Guardado: " + asignatura + " con un " + notaInput + "\n");
            }
        } while (!asignatura.equalsIgnoreCase("fin"));

         // Uso de containsKey()
        System.out.println("\n¿Quieres modificar alguna nota? (1: Si / 2: No)");
        opcion = validarOpcion(escaner);
        
        while (opcion == 1) {
            System.out.println("Escribe el nombre EXACTO de la asignatura a modificar:");
            asignatura = escaner.nextLine();
            
            if (notas.containsKey(asignatura)) {
                System.out.println("Nota actual: " + notas.get(asignatura) + ". Introduce la nueva nota:");
                
                while (!escaner.hasNextDouble()) {
                    System.out.println("¡Error! Introduce un número:");
                    escaner.nextLine();
                }
                notaInput = escaner.nextDouble();
                escaner.nextLine();

                notas.put(asignatura, notaInput);
                System.out.println("¡Nota actualizada con éxito!");
            } else {
                System.out.println("La asignatura '" + asignatura + "' no existe en el registro");
            }
            
            mostrarListado(notas);
            System.out.println("¿Quieres modificar otra nota? (1: Si / 2: No)");
            opcion = validarOpcion(escaner);
        }

        // Uso del remove()
        System.out.println("\n¿Quieres eliminar alguna asignatura? (1: Si / 2: No)");
        opcion = validarOpcion(escaner);
        
        while (opcion == 1 && !notas.isEmpty()) {
            System.out.println("Escribe el nombre de la asignatura a eliminar:");
            asignatura = escaner.nextLine();

            if (notas.remove(asignatura) != null) {
                System.out.println("Asignatura '" + asignatura + "' eliminada");
            } else {
                System.out.println("No se encontró esa asignatura");
            }
            
            mostrarListado(notas);
            if (!notas.isEmpty()) {
                System.out.println("¿Quieres eliminar otra asignatura? (1: Si / 2: No)");
                opcion = validarOpcion(escaner);
            }
        }

        // Uso de for-each e iteración sobre values()
        if (!notas.isEmpty()) {
            double suma = 0;
            for (Double n : notas.values()) {
                suma += n;
            }
            double promedio = suma / notas.size();
            System.out.println("\n========================================");
            System.out.println("        RESULTADO FINAL");
            System.out.println("========================================");
            System.out.println("Asignaturas: " + notas.size());
            System.out.println("Media Total: " + promedio);
            System.out.println("========================================");
        } else {
            System.out.println("\nNo hay datos suficientes para calcular el promedio.");
        }

        escaner.close();
        System.out.println("Programa finalizado. ¡Buen trabajo!");
    }

    // Método para mostrar el listado (Reutilizable)
    public static void mostrarListado(HashMap<String, Double> mapa) {
        System.out.println("\n--- ESTADO ACTUAL DEL REGISTRO ---");
        if (mapa.isEmpty()) {
            System.out.println("El registro está vacío");
        } else {
            for (Map.Entry<String, Double> entrada : mapa.entrySet()) {
                System.out.println("- " + entrada.getKey() + ": " + entrada.getValue());
            }
        }
        System.out.println("----------------------------------\n");
    }

    // Método para validar que el usuario pulse 1 o 2 
    public static int validarOpcion(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("¡Error! Introduce un número (1 para Si, 2 para No):");
            sc.nextLine();
        }
        int resto = sc.nextInt();
        sc.nextLine(); 
        return resto;
    }
}