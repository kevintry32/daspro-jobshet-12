package Jobsheet12;

public class PengunjungCafe12 {

    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung (Meja " + nomorMeja + "):");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }

    public static void main(String[] args) {
        daftarPengunjung(1, "Ali", "Budi", "Citra");
        daftarPengunjung(2, "Andi");
        daftarPengunjung(3, "Doni", "Eti", "Fahmi", "Galih");

        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(4, tamu);

        System.out.println("\nTotal Belanja (1 item) : Rp" + hitungTotalBelanja(15000));
        System.out.println("Total Belanja (3 item) : Rp" + hitungTotalBelanja(15000, 20000, 12000));
        System.out.println("Total Belanja (5 item) : Rp" + hitungTotalBelanja(18000, 20000, 23000, 30000, 18000));
    }
}