/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author crist
 */
public class Main {
    public static void main(String[] args) {

        int[] arreglo = {5, 3, 8, 4, 2};

        System.out.println("Arreglo original:");
        AlgoritmosOrdenamiento.imprimirArreglo(arreglo);

        AlgoritmosOrdenamiento.insertionSort(arreglo);

        System.out.println("Arreglo ordenado:");
        AlgoritmosOrdenamiento.imprimirArreglo(arreglo);
    }
}
   

