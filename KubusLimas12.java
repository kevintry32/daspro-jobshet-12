import java.util.Scanner;

public class KubusLimas12 {
    static int luasPersegi(int s) {
        return s * s;
    }

    static int volumeKubus(int s) {
        return s * s * s;
    }

    static int luasPermukaanKubus(int s) {
        return 6 * luasPersegi(s);
    }

    static double volumeLimasPersegi(int s, int t) {
        return luasPersegi(s) * t / 3.0; // 3.0 agar hasil tidak terpotong
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilih;
        do {
            System.out.println("\n===== MENU BANGUN RUANG =====");
            System.out.println("1. Volume Kubus");
            System.out.println("2. Luas Permukaan Kubus");
            System.out.println("3. Volume Limas Persegi");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilih = sc.nextInt();
            if (pilih == 1) {
                System.out.print("Sisi: ");
                System.out.println("Volume kubus = " + volumeKubus(sc.nextInt()));
            } else if (pilih == 2) {
                System.out.print("Sisi: ");
                System.out.println("Luas permukaan kubus = " + luasPermukaanKubus(sc.nextInt()));
            } else if (pilih == 3) {
                System.out.print("Sisi alas: ");
                int s = sc.nextInt();
                System.out.print("Tinggi: ");
                int t = sc.nextInt();
                System.out.println("Volume limas persegi = " + volumeLimasPersegi(s, t));
            } else if (pilih != 0) {
                System.out.println("Pilihan tidak valid");
            }
        } while (pilih != 0);
        System.out.println("Program selesai.");
    }
}