package pertemuan06;

import java.util.Scanner;
                       
public class SistemInventori {

    static Scanner input = new Scanner(System.in);

    // Daftar barang yang tersedia
    static Barang[] daftarBarang = {
        new Barang("Buku tulis", 5, 5000),
        new Barang("Pulpen", 15, 3000),
        new Barang("Pensil", 10, 2000),
        new Barang("Penghapus", 12, 1500),
        new Barang("Penggaris", 8, 4000),
        new Barang("Spidol", 10, 6000),
        new Barang("Correction tape", 5, 7000),
        new Barang("Buku gambar", 10, 8000)
    };

    // Menampilkan semua barang
    static void tampilkanBarang() {
        System.out.println("\n=== DAFTAR BARANG ===");

        for (int i = 0; i < daftarBarang.length; i++) {
            System.out.println(
                (i + 1) + ". " + daftarBarang[i].getNamaBarang()
                + " | Stok: " + daftarBarang[i].getStok()
                + " | Harga: Rp" + daftarBarang[i].getHarga()
            );
        }
    }

    // Memilih barang dan menambah stok
    static void tambahStok() {
        tampilkanBarang();

        System.out.print("\nPilih nomor barang: ");
        int nomor = input.nextInt();

        if (nomor >= 1 && nomor <= daftarBarang.length) {
            System.out.print("Jumlah tambahan stok: ");
            int jumlah = input.nextInt();

            daftarBarang[nomor - 1].tambahStok(jumlah);

            System.out.println(
                "Stok " + daftarBarang[nomor - 1].getNamaBarang()
                + " sekarang: " + daftarBarang[nomor - 1].getStok()
            );

        } else {
            System.out.println("Nomor barang tidak tersedia.");
        }
    }

    // Main program
    public static void main(String[] args) {
        int pilihan;

        do {
            System.out.println(
                "\n=== SISTEM INVENTORI TOKO ALAT TULIS ==="
            );
            System.out.println("1. Lihat Semua Barang");
            System.out.println("2. Tambah Stok Barang");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    tampilkanBarang();
                    break;

                case 2:
                    tambahStok();
                    break;

                case 0:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 0);

        input.close();
    }
}