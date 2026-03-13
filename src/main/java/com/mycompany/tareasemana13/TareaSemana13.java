/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tareasemana13;

/**
 *
 * @author User
 */
public class TareaSemana13 {
    
public static void main(String[] args) {
        // 1. Declaración de parámetros (las notas del estudiante)
        double notaMatematicas =8;
        double notaFisica = 9;
        double notaProgramacion = 10;

        // 2. Llamada al método pasando los valores
        double promedioFinal = obtenerPromedio(notaMatematicas, notaFisica, notaProgramacion);

        // 3. Mostrar el resultado en la consola de NetBeans
        System.out.println("--- Reporte de Calificaciones ---");
        System.out.println("El promedio obtenido es: " + promedioFinal);
        
        // Lógica adicional opcional: verificar si aprobó
        if (promedioFinal >= 7.0) {
            System.out.println("Estado: Aprobado");
        } else {
            System.out.println("Estado: Reprobado");
        }
    }

    /**
     * Método que recibe tres notas y devuelve el promedio aritmético.
     */
    public static double obtenerPromedio(double n1, double n2, double n3) {
        // Realiza el cálculo (Proceso)
        double suma = n1 + n2 + n3;
        double resultado = suma / 3;
        
        // Retorna el valor al punto donde fue llamado (Salida)
        return resultado;
    }
}