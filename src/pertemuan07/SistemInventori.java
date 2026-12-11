package pertemuan07;

import java.util.Scanner;

public class SistemInventori {
    static Scanner input = new Scanner(System.in);

    // Daftar barang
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
                + " | Kategori: " + daftarBarang[i].kategori
            );
        }
    }

    // Menambah stok barang
    static void tambahStok() {
        tampilkanBarang();
        System.out.print("Pilih nomor barang: ");
        int nomor = input.nextInt();

        if (nomor >= 1 && nomor <= daftarBarang.length) {
            System.out.print("Jumlah tambahan stok: ");
            int jumlah = input.nextInt();

            daftarBarang[nomor - 1].tambahStok(jumlah);

            System.out.println(
                "Stok sekarang: "
                + daftarBarang[nomor - 1].getStok()
            );
        } else {
            System.out.println("Nomor barang tidak tersedia.");
        }
    }

    // Mengurangi stok barang
    static void kurangiStok() {
        tampilkanBarang();
        System.out.print("Pilih nomor barang: ");
        int nomor = input.nextInt();

        if (nomor >= 1 && nomor <= daftarBarang.length) {
            System.out.print("Jumlah stok yang dikurangi: ");
            int jumlah = input.nextInt();

            daftarBarang[nomor - 1].kurangiStok(jumlah);

            System.out.println(
                "Stok sekarang: "
                + daftarBarang[nomor - 1].getStok()
            );
        } else {
            System.out.println("Nomor barang tidak tersedia.");
        }
    }

    // MEMORY MANAGEMENT
    static void memoryManagement() {
        System.out.println("\n=== MEMORY MANAGEMENT ===");

        // 1. Call Frames - Simple Variables
        System.out.println("\n1. CALL FRAMES - SIMPLE VARIABLES");

        int jumlahBarang = daftarBarang.length;
        double totalHarga = 15000.0;

        System.out.println("Jumlah barang: " + jumlahBarang);
        System.out.println("Contoh nilai harga: " + totalHarga);

        // Memanggil method dengan parameter sederhana
        tampilkanDataSederhana(jumlahBarang, totalHarga);

        // 2. Call Frames - Reference Variables
        System.out.println("\n2. CALL FRAMES - REFERENCE VARIABLES");

        Barang barangSementara =
            new Barang("Buku sementara", 10, 5000);

        System.out.println("Objek Barang sementara berhasil dibuat.");

        // Mengirim referensi objek ke method lain
        tampilkanDataObjek(barangSementara);

        // Menghapus referensi objek sementara
        barangSementara = null;

        System.out.println(
            "\nReferensi barang sementara sudah diatur menjadi null."
        );

        // Meminta JVM menjalankan Garbage Collection
        System.gc();

        System.out.println(
            "Permintaan Garbage Collection telah dikirim."
        );

        System.out.println("\n=== MEMORY MANAGEMENT SELESAI ===");
    }

    // Method dengan parameter variabel sederhana
    static void tampilkanDataSederhana(
        int jumlah, double harga
    ) {
        System.out.println(
            "\nMethod tampilkanDataSederhana() dipanggil."
        );
        System.out.println("Parameter jumlah: " + jumlah);
        System.out.println("Parameter harga: " + harga);
    }

    // Method dengan parameter berupa referensi objek
    static void tampilkanDataObjek(Barang barang) {
        System.out.println(
            "\nMethod tampilkanDataObjek() dipanggil."
        );
        System.out.println("Nama barang: " + barang.getNamaBarang());
        System.out.println("Stok barang: " + barang.getStok());
        System.out.println("Harga barang: " + barang.getHarga());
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
            System.out.println("3. Kurangi Stok Barang");
            System.out.println("4. Memory Management");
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

                case 3:
                    kurangiStok();
                    break;

                case 4:
                    memoryManagement();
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