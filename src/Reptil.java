
public class Reptil extends Hewan {

    private String jenisKulit;

    // Constructor
    public Reptil(String nama, String habitat,
                  int umur, String jenisKulit) {

        super(nama, habitat, umur);
        this.jenisKulit = jenisKulit;
        kelompok = "Reptil";
    }

    // Overriding
    @Override
    public void tampilkanCiri() {
        super.catatKarakteristik("Kulit bersisik dan bernapas dengan paru-paru.");

        System.out.println(getNama() + " memiliki jenis kulit "
                + jenisKulit + ".");
    }
}
