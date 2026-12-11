package pertemuan04;

import java.util.Scanner;

public class SistemInventori {

    static Scanner input = new Scanner(System.in);

    static String[] namaBarang = {
        "Buku tulis",
        "Pulpen",
        "Pensil",
        "Penghapus",
        "Penggaris",
        "Spidol",
        "Correction tape",
        "Buku gambar"
    };

    static int[] stok = {5, 15, 10, 12, 8, 10, 5, 10};

    static double[] harga = {
        5000, 3000, 2000, 1500,
        4000, 6000, 7000, 8000
    };

    static int jumlahBarang = namaBarang.length;

    static void tampilkanBarang() {
        System.out.println("\n=== DAFTAR BARANG ===");

        for (int i = 0; i < jumlahBarang; i++) {
            System.out.println(
                (i + 1) + ". " + namaBarang[i]
                + " | Stok: " + stok[i]
                + " | Harga: Rp" + harga[i]
            );
        }
    }

    static void tambahBarang() {
        tampilkanBarang();

        System.out.print("\nPilih nomor barang: ");
        int nomor = input.nextInt();

        if (nomor >= 1 && nomor <= jumlahBarang) {
            System.out.print("Jumlah yang ditambahkan: ");
            int jumlah = input.nextInt();

            if (jumlah > 0) {
                tambahStok(nomor - 1, jumlah);
            } else {
                System.out.println(
                    "Jumlah harus lebih dari 0!"
                );
            }
        } else {
            System.out.println("Nomor barang tidak tersedia.");
        }
    }

    static void tambahStok(int nomor, int jumlah) {
        stok[nomor] = stok[nomor] + jumlah;

        System.out.println(
            "Stok " + namaBarang[nomor]
            + " berhasil ditambahkan!"
        );

        System.out.println(
            "Stok sekarang: " + stok[nomor]
        );
    }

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
                    tambahBarang();
                    break;

                case 0:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println(
                        "Pilihan tidak tersedia."
                    );
            }

        } while (pilihan != 0);
    }
}