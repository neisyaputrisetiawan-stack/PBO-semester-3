
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Hewan[] daftarHewan = new Hewan[3];

        //data hewan
        for (int i = 0; i < daftarHewan.length; i++) {

            System.out.println("\n=== PILIH DATA HEWAN ===");
            System.out.println("1. Mamalia");
            System.out.println("2. Unggas");
            System.out.println("3. Reptil");
            System.out.print("Pilih kelompok hewan: ");

            int pilihan = input.nextInt();
            input.nextLine();

            if (pilihan < 1 || pilihan > 3) {
                System.out.println("Pilihan tidak valid!");
                i--;
                continue;
            }

            System.out.print("Masukkan nama hewan: ");
            String nama = input.nextLine();

            System.out.print("Masukkan habitat: ");
            String habitat = input.nextLine();

            System.out.print("Masukkan umur: ");
            int umur = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:
                    System.out.print("Jenis makanan: ");
                    String makanan = input.nextLine();

                    daftarHewan[i] = new Mamalia(
                            nama, habitat, umur, makanan);
                    break;

                case 2:
                    System.out.print("Jenis paruh: ");
                    String paruh = input.nextLine();

                    daftarHewan[i] = new Unggas(
                            nama, habitat, umur, paruh);
                    break;

                case 3:
                    System.out.print("Jenis kulit: ");
                    String kulit = input.nextLine();

                    daftarHewan[i] = new Reptil(
                            nama, habitat, umur, kulit);
                    break;
            }
        }

        //seluruh data hewan
        System.out.println("\n===== DATA SELURUH HEWAN =====");

        for (int i = 0; i < daftarHewan.length; i++) {

            System.out.println("\nData Hewan ke-" + (i + 1));

            daftarHewan[i].info();
            daftarHewan[i].tampilkanCiri();

            System.out.println("----------------------------");
        }

        input.close();
    }
}