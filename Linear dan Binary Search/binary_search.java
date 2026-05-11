import java.util.Scanner;

public class BinarySearchExperiment {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah data (n): ");
        int n = input.nextInt();

        int[] data = new int[n];

        // data sudah terurut
        for (int i = 0; i < n; i++) {
            data[i] = i;
        }

        int target = n - 1;

        long startTime = System.nanoTime();

        // BINARY SEARCH
        int left = 0;
        int right = n - 1;
        int result = -1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (data[mid] == target) {
                result = mid;
                break;
            }

            if (data[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        long endTime = System.nanoTime();

        System.out.println("Index ditemukan: " + result);
        System.out.println("Waktu eksekusi: " + (endTime - startTime) + " ns");
    }
}