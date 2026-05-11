import java.util.Scanner;

public class TimeComplexityExperiment {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah data (n): ");
        int n = input.nextInt();

        long startTime = System.nanoTime(); // mulai pengukuran

        // ==========================
        // ALGORITMA YANG DIUJI
        // ==========================
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += i;
        }
        // ==========================

        long endTime = System.nanoTime(); // akhir pengukuran

        long duration = endTime - startTime;

        System.out.println("Hasil sum = " + sum);
        System.out.println("Waktu eksekusi (nanodetik): " + duration);
        System.out.println("Waktu eksekusi (milidetik): " + (duration / 1_000_000.0));
    }
}