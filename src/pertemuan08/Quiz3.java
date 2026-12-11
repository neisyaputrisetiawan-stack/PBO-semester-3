package pertemuan08;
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
    String nim;

    Student(String nama, String nim) {
        super(nama);
        this.nim = nim;
    }

    void tampilkanNim() {
        System.out.println("NIM: " + nim);
    }
}

class CollegeStudent extends Student {
    String jurusan;

    CollegeStudent(String nama, String nim, String jurusan) {
        super(nama, nim);
        this.jurusan = jurusan;
    }

    void tampilkanData() {
        tampilkanNama();
        tampilkanNim();
        System.out.println("Jurusan: " + jurusan);
    }
}

public class Quiz3 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();

        System.out.print("Masukkan NIM: ");
        String nim = input.nextLine();

        System.out.print("Masukkan Jurusan: ");
        String jurusan = input.nextLine();

        CollegeStudent mahasiswa =
            new CollegeStudent(nama, nim, jurusan);

        System.out.println("\n=== DATA MAHASISWA ===");
        mahasiswa.tampilkanData();

        input.close();
    }
}

