import java.util.Scanner;

public class LinearSearchExperiment {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah data (n): ");
        int n = input.nextInt();

        int[] data = new int[n];

        // isi data
        for (int i = 0; i < n; i++) {
            data[i] = i;
        }

        int target = n - 1; // worst case

        long startTime = System.nanoTime();

        // LINEAR SEARCH
        int index = -1;
        for (int i = 0; i < n; i++) {
            if (data[i] == target) {
                index = i;
                break;
            }
        }

        long endTime = System.nanoTime();

        System.out.println("Index ditemukan: " + index);
        System.out.println("Waktu eksekusi: " + (endTime - startTime) + " ns");
    }
}