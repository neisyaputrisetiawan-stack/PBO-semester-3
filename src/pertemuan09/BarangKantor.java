package pertemuan09;
public class BarangKantor extends Barang {

    // Constructor
    public BarangKantor(String namaBarang, int stok, double harga) {
        super(namaBarang, stok, harga);
        kategori = "Perlengkapan Kantor";
    }

    // Override method kategori
    @Override
    public String getKategori() {
        return kategori;
    }
}