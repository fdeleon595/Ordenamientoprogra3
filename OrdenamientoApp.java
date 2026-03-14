package app;

import java.util.*;

public class OrdenamientoApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("\n=== MENÚ DE MÉTODOS DE ORDENAMIENTO ===");
            System.out.println("1. Selection sort (selección)");
            System.out.println("2. Bubble sort (burbuja)");
            System.out.println("3. Insertion sort (inserción)");
            System.out.println("4. Merge sort (combinación)");
            System.out.println("5. Quick sort (rápida)");
            System.out.println("6. Heap sort (montón)");
            System.out.println("7. Counting sort (conteo)");
            System.out.println("8. Radix sort (raíz)");
            System.out.println("9. Bucket sort (cubo)");
            System.out.println("10. Salir");
            System.out.print("Elige una opción: ");
            
            try {
                opcion = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Por favor, ingresa un número válido.");
                scanner.next(); 
                continue;
            }

            if (opcion >= 1 && opcion <= 9) {
                int[] arreglo = generarArreglo(15); 
                System.out.println("\nArreglo Original: " + Arrays.toString(arreglo));

                long inicio = System.nanoTime();

                switch (opcion) {
                    case 1: selectionSort(arreglo); break;
                    case 2: bubbleSort(arreglo); break;
                    case 3: insertionSort(arreglo); break;
                    case 4: mergeSort(arreglo, 0, arreglo.length - 1); break;
                    case 5: quickSort(arreglo, 0, arreglo.length - 1); break;
                    case 6: heapSort(arreglo); break;
                    case 7: countingSort(arreglo); break;
                    case 8: radixSort(arreglo); break;
                    case 9: bucketSort(arreglo); break;
                }

                long fin = System.nanoTime();
                System.out.println("Arreglo Ordenado: " + Arrays.toString(arreglo));
                System.out.println("Tiempo de ejecución: " + (fin - inicio) / 1000000.0 + " ms");
            } else if (opcion != 10) {
                System.out.println("Opción no válida.");
            }

        } while (opcion != 10);

        System.out.println("¡Programa terminado exitosamente!");
        scanner.close();
    }

    public static int[] generarArreglo(int n) {
        int[] arr = new int[n];
        Random rand = new Random();
        for (int i = 0; i < n; i++) {
            arr[i] = rand.nextInt(100); 
        }
        return arr;
    }

    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }

    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; ++i) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
    }

    public static void mergeSort(int[] arr, int l, int r) {
        if (l < r) {
            int m = l + (r - l) / 2;
            mergeSort(arr, l, m);
            mergeSort(arr, m + 1, r);
            merge(arr, l, m, r);
        }
    }

    private static void merge(int[] arr, int l, int m, int r) {
        int n1 = m - l + 1; int n2 = r - m;
        int[] L = new int[n1]; int[] R = new int[n2];
        for (int i = 0; i < n1; ++i) L[i] = arr[l + i];
        for (int j = 0; j < n2; ++j) R[j] = arr[m + 1 + j];
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) { arr[k] = L[i]; i++; } 
            else { arr[k] = R[j]; j++; }
            k++;
        }
        while (i < n1) { arr[k] = L[i]; i++; k++; }
        while (j < n2) { arr[k] = R[j]; j++; k++; }
    }

    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
            }
        }
        int temp = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = temp;
        return i + 1;
    }

    public static void heapSort(int[] arr) {
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) heapify(arr, n, i);
        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0]; arr[0] = arr[i]; arr[i] = temp;
            heapify(arr, i, 0);
        }
    }

    private static void heapify(int[] arr, int n, int i) {
        int largest = i; int l = 2 * i + 1; int r = 2 * i + 2;
        if (l < n && arr[l] > arr[largest]) largest = l;
        if (r < n && arr[r] > arr[largest]) largest = r;
        if (largest != i) {
            int swap = arr[i]; arr[i] = arr[largest]; arr[largest] = swap;
            heapify(arr, n, largest);
        }
    }

    public static void countingSort(int[] arr) {
        int max = Arrays.stream(arr).max().getAsInt();
        int[] count = new int[max + 1];
        int[] output = new int[arr.length];
        for (int i = 0; i < arr.length; i++) count[arr[i]]++;
        for (int i = 1; i <= max; i++) count[i] += count[i - 1];
        for (int i = arr.length - 1; i >= 0; i--) {
            output[count[arr[i]] - 1] = arr[i];
            count[arr[i]]--;
        }
        System.arraycopy(output, 0, arr, 0, arr.length);
    }

    public static void radixSort(int[] arr) {
        int max = Arrays.stream(arr).max().getAsInt();
        for (int exp = 1; max / exp > 0; exp *= 10) countSortForRadix(arr, arr.length, exp);
    }

    private static void countSortForRadix(int[] arr, int n, int exp) {
        int[] output = new int[n]; int[] count = new int[10];
        Arrays.fill(count, 0);
        for (int i = 0; i < n; i++) count[(arr[i] / exp) % 10]++;
        for (int i = 1; i < 10; i++) count[i] += count[i - 1];
        for (int i = n - 1; i >= 0; i--) {
            output[count[(arr[i] / exp) % 10] - 1] = arr[i];
            count[(arr[i] / exp) % 10]--;
        }
        System.arraycopy(output, 0, arr, 0, n);
    }

    public static void bucketSort(int[] arr) {
        int max = Arrays.stream(arr).max().getAsInt();
        int bucketCount = (int) Math.sqrt(arr.length);
        List<List<Integer>> buckets = new ArrayList<>(bucketCount);
        for (int i = 0; i < bucketCount; i++) buckets.add(new ArrayList<>());
        for (int num : arr) {
            int bucketIdx = (num * bucketCount) / (max + 1);
            buckets.get(bucketIdx).add(num);
        }
        int index = 0;
        for (List<Integer> bucket : buckets) {
            Collections.sort(bucket);
            for (int num : bucket) {
                arr[index++] = num;
            }
        }
    }
}