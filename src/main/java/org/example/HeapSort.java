package org.example;

public class HeapSort {

    public static void heapSort(int[] arr) {
        int n = arr.length;

        // Este es la cpontrucción del  heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        // Extraer elementos del heap
        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
        }
    }

    static void heapify(int[] arr, int n, int i) {
        int mayor = i;
        int izq = 2 * i + 1;
        int der = 2 * i + 2;

        if (izq < n && arr[izq] > arr[mayor]) {
            mayor = izq;
        }

        if (der < n && arr[der] > arr[mayor]) {
            mayor = der;
        }

        if (mayor != i) {
            int temp = arr[i];
            arr[i] = arr[mayor];
            arr[mayor] = temp;

            heapify(arr, n, mayor);
        }
    }

    static void mostrar(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        // Ejemplo 1
        int[] arr1 = {12, 11, 13, 5, 6, 7};
        System.out.println("Original:");
        mostrar(arr1);
        heapSort(arr1);
        System.out.println("Ordenado:");
        mostrar(arr1);

        System.out.println();

        // Ejemplo 2
        int[] arr2 = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Original:");
        mostrar(arr2);
        heapSort(arr2);
        System.out.println("Ordenado:");
        mostrar(arr2);

        System.out.println();
        System.out.println("--- Datos para la tabla ---");
        medirTiempos();
    }

    static void medirTiempos() {
        int[] tamaños = {100, 500, 1000, 5000, 10000, 50000, 100000};

        System.out.println("Tamaño\t\tTiempo(ms)\tOperaciones");

        for (int tam : tamaños) {
            int[] arr = new int[tam];
            for (int i = 0; i < tam; i++) {
                arr[i] = (int)(Math.random() * 10000);
            }

            long inicio = System.nanoTime();
            heapSort(arr);
            long fin = System.nanoTime();

            double tiempo = (fin - inicio) / 1000000.0;
            int ops = (int)(tam * (Math.log(tam) / Math.log(2)));

            System.out.println(tam + "\t\t" + String.format("%.2f", tiempo) + "\t\t" + ops);
        }
    }
}
