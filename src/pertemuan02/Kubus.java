package pertemuan02;
import java.util.Scanner;

public class Kubus {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan panjang sisi kubus:");
        double sisi = input.nextDouble();

        double Volume = sisi * sisi * sisi;

        System.out.println("Volume kubus =" + Volume);

        input.close();
    }
}
