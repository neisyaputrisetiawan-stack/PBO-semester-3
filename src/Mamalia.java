
public class Mamalia extends Hewan {

    private String jenisMakanan;

    // Constructor
    public Mamalia(String nama, String habitat,
                   int umur, String jenisMakanan) {

        super(nama, habitat, umur);
        this.jenisMakanan = jenisMakanan;
        kelompok = "Mamalia";
    }

    // Override
    @Override
    public void tampilkanCiri() {
        super.catatKarakteristik("Melahirkan dan menyusui.");

        System.out.println(getNama() + " termasuk mamalia "
                + "dengan makanan " + jenisMakanan + ".");
    }
}
