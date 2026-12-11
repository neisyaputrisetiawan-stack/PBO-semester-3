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