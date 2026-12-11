package pertemuan09;
public class BarangSekolah extends Barang {

    // Constructor
    public BarangSekolah(String namaBarang, int stok, double harga) {
        super(namaBarang, stok, harga);
        kategori = "Perlengkapan Sekolah";
    }

    // Override method kategori
    @Override
    public String getKategori() {
        return kategori;
    }
}