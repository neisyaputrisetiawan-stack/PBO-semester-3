package QUIZ;
import java.util.Scanner;

class Person {
    String nama;

    Person(String nama) {
        this.nama = nama;
    }

    void tampilkanNama() {
        System.out.println("Nama: " + nama);
    }
}

class Student extends Person {
    String jurusan;

    Student(String nama, String jurusan) {
        super(nama);
        this.jurusan = jurusan;
    }

    void tampilkanJurusan() {
        System.out.println("Jurusan: " + jurusan);
    }
}

class CollegeStudent extends Student {

    CollegeStudent(String nama, String jurusan) {
        super(nama, jurusan);
    }

    void tampilkanInfo() {
        tampilkanNama();
        tampilkanJurusan();
        System.out.println("Status: Mahasiswa");
    }
}

class Teacher extends Person {

    Teacher(String nama) {
        super(nama);
    }

    void tampilkanInfo() {
        tampilkanNama();
        System.out.println("Pekerjaan: Guru");
    }
}

public class Quiz3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== DATA MAHASISWA ===");

        System.out.print("Masukkan nama mahasiswa: ");
        String namaMahasiswa = input.nextLine();

        System.out.print("Masukkan jurusan: ");
        String jurusan = input.nextLine();

        System.out.println("\n=== DATA GURU ===");

        System.out.print("Masukkan nama guru: ");
        String namaGuru = input.nextLine();

        CollegeStudent mahasiswa =
            new CollegeStudent(namaMahasiswa, jurusan);

        Teacher guru = new Teacher(namaGuru);

        System.out.println("\n=== HASIL DATA ===");

        mahasiswa.tampilkanInfo();

        System.out.println();

        guru.tampilkanInfo();

    }
}
