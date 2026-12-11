
public class Hewan {

    // Private
    private String nama;
    private String habitat;
    private int umur;

    // Protected
    protected String kelompok;

    // Constructor
    public Hewan(String nama, String habitat, int umur) {
        this.nama = nama;
        this.habitat = habitat;
        this.umur = umur;
    }

    // Getter
    public String getNama() {
        return nama;
    }

    public String getHabitat() {
        return habitat;
    }

    public int getUmur() {
        return umur;
    }

    // Setter
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public void setUmur(int umur) {
        if (umur >= 0) {
            this.umur = umur;
        }
    }

    // Method
    public void info() {
        System.out.println("Nama    : " + nama);
        System.out.println("Habitat : " + habitat);
        System.out.println("Umur    : " + umur + " tahun");
        System.out.println("Kelompok: " + kelompok);
    }

    protected void catatKarakteristik(String ciri) {
        System.out.println("Karakteristik: " + ciri);
    }

    public void tampilkanCiri() {
        System.out.println("Hewan memiliki karakteristik masing-masing.");
    }
}
