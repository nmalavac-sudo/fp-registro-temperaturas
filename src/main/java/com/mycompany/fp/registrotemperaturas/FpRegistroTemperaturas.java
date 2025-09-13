/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */



package com.mycompany.fp.registrotemperaturas;

import java.util.Random;

public class FpRegistroTemperaturas {
    public static void main(String[] args) {
        // Definir ciudades, semanas y días
        String[] ciudades = {"Quito", "Guayaquil"};
        String[] semanas = {"Semana 1", "Semana 2"};
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};

        // Crear matriz 3D: [ciudad][semana][día]
        int[][][] temperaturas = new int[ciudades.length][semanas.length][dias.length];

        Random random = new Random();

        // Llenar la matriz con temperaturas aleatorias (ejemplo: entre 15 y 35 °C)
        for (int c = 0; c < ciudades.length; c++) {
            for (int s = 0; s < semanas.length; s++) {
                for (int d = 0; d < dias.length; d++) {
                    temperaturas[c][s][d] = random.nextInt(21) + 15; // valores 15 - 35
                }
            }
        }

        // Imprimir la información
        for (int c = 0; c < ciudades.length; c++) {
            System.out.println("=== " + ciudades[c] + " ===");
            for (int s = 0; s < semanas.length; s++) {
                System.out.println("  " + semanas[s] + ":");
                for (int d = 0; d < dias.length; d++) {
                    System.out.println("    " + dias[d] + " -> " + temperaturas[c][s][d] + " °C");
                }
            }
            System.out.println();
 }
}
}
