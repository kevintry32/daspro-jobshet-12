import java.util.Scanner;

-public class RekapLaundryDinamis12 {
    static int[][] inputData(Scanner sc, String[] layanan, int jmlHari) {
        int[][] data = new int[layanan.length][jmlHari];
        for (int i = 0; i < layanan.length; i++)
            for (int j = 0; j < jmlHari; j++) {
                System.out.print(layanan[i] + " - Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        return data;
    }

    static void tampilTabel(int[][] data, String[] layanan) {
        System.out.printf("%-14s", "Layanan");
        for (int j = 0; j < data[0].length; j++) System.out.printf("%10s", "Hari ke-" + (j + 1));
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-14s", layanan[i]);
            for (int v : data[i]) System.out.printf("%10d", v);
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idx) {
        int t = 0;
        for (int v : data[idx]) t += v;
        return t;
    }

    static int hariTersibuk(int[][] data) {
        int idxMax = 0, max = -1;
        for (int j = 0; j < data[0].length; j++) {
            int total = 0;
            for (int i = 0; i < data.length; i++) total += data[i][j];
            if (total > max) { max = total; idxMax = j; }
        }
        return idxMax;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Jumlah layanan: ");
        int n = sc.nextInt();
        System.out.print("Jumlah hari: ");
        int h = sc.nextInt();
        String[] layanan = new String[n];
        int[] harga = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            sc.nextLine();
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg: ");
            harga[i] = sc.nextInt();
        }
        int[][] data = inputData(sc, layanan, h);
        System.out.println();
        tampilTabel(data, layanan);
        int idx = 0, semua = 0;
        for (int i = 0; i < n; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idx)) idx = i;
            semua += totalPerLayanan(data, i) * harga[i];
        }
        System.out.println("\nLayanan tertinggi: " + layanan[idx] + " (" + totalPerLayanan(data, idx) + " kg)");
        System.out.println("Hari tersibuk: Hari ke-" + (hariTersibuk(data) + 1));
        System.out.printf("Total pendapatan: Rp%,d%n", semua);
    }
}