import java.util.Scanner;

public class RekapLaundry12 {
    static String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
    static int[] harga = {6000, 8000, 5000, 12000};
    static String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

    static int[][] inputData(Scanner sc) {
        int[][] data = new int[layanan.length][hari.length];
        for (int i = 0; i < layanan.length; i++) {
            for (int j = 0; j < hari.length; j++) {
                System.out.print(layanan[i] + " - " + hari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
        return data;
    }

    static void tampilTabel(int[][] data) {
        System.out.printf("%-14s", "Layanan");
        for (String h : hari) System.out.printf("%8s", h);
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-14s", layanan[i]);
            for (int j = 0; j < data[i].length; j++) System.out.printf("%8d", data[i][j]);
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int v : data[idxLayanan]) total += v;
        return total;
    }

    static void layananTertinggi(int[][] data) {
        int idx = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idx)) idx = i;
        }
        System.out.println("Layanan tertinggi: " + layanan[idx] + " (" + totalPerLayanan(data, idx) + " kg)");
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

    static void pendapatan(int[][] data) {
        int semua = 0;
        for (int i = 0; i < data.length; i++) {
            int p = totalPerLayanan(data, i) * harga[i];
            semua += p;
            System.out.printf("Pendapatan %-13s: Rp%,d%n", layanan[i], p);
        }
        System.out.printf("Total pendapatan       : Rp%,d%n", semua);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] data = inputData(sc);
        System.out.println();
        tampilTabel(data);
        System.out.println();
        for (int i = 0; i < layanan.length; i++)
            System.out.println("Total " + layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        layananTertinggi(data);
        System.out.println("Hari tersibuk: " + hari[hariTersibuk(data)]);
        System.out.println();
        pendapatan(data);
    }
}