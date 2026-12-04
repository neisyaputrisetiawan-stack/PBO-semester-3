package QUIZ;
import java.util.Scanner;

class Employee {
    String nama;

    Employee(String nama) {
        this.nama = nama;
    }

    void tampilkanNama() {
        System.out.println("Nama: " + nama);
    }
}

class Manager extends Employee {
    String departemen;

    Manager(String nama, String departemen) {
        super(nama);
        this.departemen = departemen;
    }

    void tampilkanDepartemen() {
        System.out.println("Departemen: " + departemen);
    }
}

class Director extends Manager {

    Director(String nama, String departemen) {
        super(nama, departemen);
    }

    void tampilkanInfo() {
        tampilkanNama();
        tampilkanDepartemen();
        System.out.println("Jabatan: Director");
    }
}

public class Quiz1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama: ");
        String nama = input.nextLine();

        System.out.print("Masukkan departemen: ");
        String departemen = input.nextLine();

        Director data = new Director(nama, departemen);

        System.out.println("\n=== DATA EMPLOYEE ===");
        data.tampilkanInfo();

    }
}
