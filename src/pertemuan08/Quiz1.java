package pertemuan08;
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

    void tampilkanManager() {
        tampilkanNama();
        System.out.println("Departemen: " + departemen);
    }
}

class Programmer extends Employee {
    String bahasaPemrograman;

    Programmer(String nama, String bahasaPemrograman) {
        super(nama);
        this.bahasaPemrograman = bahasaPemrograman;
    }

    void tampilkanProgrammer() {
        tampilkanNama();
        System.out.println("Bahasa Pemrograman: " + bahasaPemrograman);
    }
}

public class Quiz1 {
    public static void main(String[] args) {

        Manager manager = new Manager("Andi", "Keuangan");
        Programmer programmer = new Programmer("Budi", "Java");

        System.out.println("=== DATA MANAGER ===");
        manager.tampilkanManager();

        System.out.println("\n=== DATA PROGRAMMER ===");
        programmer.tampilkanProgrammer();
    }
}

