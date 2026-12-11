package pertemuan05;

public class Barang {

    private String namaBarang;
    private int stok;
    private double harga;

    // Constructor
    public Barang(String namaBarang, int stok, double harga) {
        this.namaBarang = namaBarang;
        this.stok = stok;
        this.harga = harga;
    }

    // Getter
    public String getNamaBarang() {
        return namaBarang;
    }

    public int getStok() {
        return stok;
    }

    public double getHarga() {
        return harga;
    }

    // Setter
    public void setStok(int stok) {
        if (stok >= 0) {
            this.stok = stok;
        }
    }

    // Menambah stok
    public void tambahStok(int jumlah) {
        if (jumlah > 0) {
            stok += jumlah;
            System.out.println("Stok berhasil ditambahkan!");
        } else {
            System.out.println("Jumlah harus lebih dari 0!");
        }
    }
}
