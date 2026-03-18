/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author crist
 */
public class AlgoritmosOrdenamiento {
   // Metodo que implementa el algoritmo Bubble Sort
    /*public static void bubbleSort(int[] arreglo) {

        int n = arreglo.length; 
        // 1 operacion - asignación del tamaño del arreglo

        for (int i = 0; i < n - 1; i++) { 
        // inicializacion (1) + comparacion (n) + incremento (n)

            for (int j = 0; j < n - i - 1; j++) { 
            // inicializacion (1) + comparaciones (≈ n²) + incrementos (≈ n²)

                if (arreglo[j] > arreglo[j + 1]) { 
                // 1 operacion de comparacion

                    int temp = arreglo[j]; 
                    // 1 operacion - asignacion

                    arreglo[j] = arreglo[j + 1]; 
                    // 1 operacion - asignacion

                    arreglo[j + 1] = temp; 
                    // 1 operacion - asignacion

                }
            }
        }
    }

    // Metodo para imprimir el arreglo
    public static void imprimirArreglo(int[] arreglo) {

        for (int num : arreglo) { 
        // n iteraciones

            System.out.print(num + " "); 
            // 1 operación por iteración - impresión

        }

        System.out.println(); 
        // 1 operación - salto de línea 
    }*/
          
      
    
    //INSERTION SORT
    public static void insertionSort(int[] arr){ 
    int n = arr.length; // 1 asignación

    for (int i = 1; i < n; i++){ // 1 asignación + n comparaciones + n incrementos
        int key = arr[i]; // n asignaciones
        int j = i - 1; // n asignaciones

        while (j >= 0 && arr[j] > key){ // comparaciones (depende del caso)
            arr[j + 1] = arr[j]; // asignación
            j = j - 1; // asignación
        }

        arr[j + 1] = key; // asignación
        
        // Operaciones aproximadas:
        // T(n) = 1 + n(4) + n(n)
        // T(n) ≈ n^2 + 4n + 1
        
        // Complejidad:
        // Mejor caso: O(n)
        // Peor caso: O(n^2)
        // Caso promedio: O(n^2)
        
        
        }
    }
    public static void imprimirArreglo(int[] arr) {
    for (int num : arr) {
        System.out.print(num + " ");
    }
    System.out.println();
}
}