package pertemuan08;
import java.util.Scanner;

class Fruit {
    String warna;

    Fruit(String warna) {
        this.warna = warna;
    }

    void tampilkanWarna() {
        System.out.println("Warna: " + warna);
    }
}

class Apple extends Fruit {
    Apple(String warna) {
        super(warna);
    }

    void tampilkanInfo() {
        System.out.println("Buah: Apel");
        tampilkanWarna();
    }
}

class Banana extends Fruit {
    Banana(String warna) {
        super(warna);
    }

    void tampilkanInfo() {
        System.out.println("Buah: Pisang");
        tampilkanWarna();
    }
}

public class Quiz2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan warna apel: ");
        String warnaApel = input.nextLine();

        System.out.print("Masukkan warna pisang: ");
        String warnaPisang = input.nextLine();

        Apple apel = new Apple(warnaApel);
        Banana pisang = new Banana(warnaPisang);

        System.out.println("\n=== DATA BUAH ===");
        apel.tampilkanInfo();

        System.out.println();

        pisang.tampilkanInfo();

        input.close();
    }
}
