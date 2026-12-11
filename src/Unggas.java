
public class Unggas extends Hewan {

    private String jenisParuh;

    // Constructor
    public Unggas(String nama, String habitat,
                  int umur, String jenisParuh) {

        super(nama, habitat, umur);
        this.jenisParuh = jenisParuh;
        kelompok = "Unggas";
    }

    // Overriding
    @Override
    public void tampilkanCiri() {
        super.catatKarakteristik("Memiliki bulu, sayap, dan bertelur.");

        System.out.println(getNama() + " memiliki bentuk paruh "
                + jenisParuh + ".");
    }
}
