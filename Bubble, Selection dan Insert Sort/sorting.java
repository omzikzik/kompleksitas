import java.util.Random;
import java.util.Scanner;

public class SortingExperiment {

    // Bubble Sort
    static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++)
            for (int j = 0; j < n - i - 1; j++)
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
    }

    // Selection Sort
    static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++)
                if (arr[j] < arr[min])
                    min = j;

            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }
    }

    // Insertion Sort
    static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    static int[] generateData(int n) {
        Random r = new Random();
        int[] data = new int[n];
        for (int i = 0; i < n; i++) {
            data[i] = r.nextInt(10000);
        }
        return data;
    }

    static int[] copyArray(int[] arr) {
        int[] newArr = new int[arr.length];
        System.arraycopy(arr, 0, newArr, 0, arr.length);
        return newArr;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah data (n): ");
        int n = sc.nextInt();

        int[] data = generateData(n);

        // ================= BUBBLE SORT =================
        int[] arr1 = copyArray(data);
        long start = System.nanoTime();
        bubbleSort(arr1);
        long end = System.nanoTime();
        System.out.println("Bubble Sort: " + (end - start) + " ns");

        // ================= SELECTION SORT =================
        int[] arr2 = copyArray(data);
        start = System.nanoTime();
        selectionSort(arr2);
        end = System.nanoTime();
        System.out.println("Selection Sort: " + (end - start) + " ns");

        // ================= INSERTION SORT =================
        int[] arr3 = copyArray(data);
        start = System.nanoTime();
        insertionSort(arr3);
        end = System.nanoTime();
        System.out.println("Insertion Sort: " + (end - start) + " ns");
    }
}