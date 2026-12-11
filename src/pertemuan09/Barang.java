package pertemuan09;

public class Barang {
    private String namaBarang;
    private int stok;
    private double harga;
    protected String kategori;

    // Constructor
    public Barang(String namaBarang, int stok, double harga) {
        this.namaBarang = namaBarang;
        this.stok = stok;
        this.harga = harga;
        this.kategori = "Alat Tulis";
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

    public String getKategori() {
        return kategori;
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

    //Mengurangi stok
    public void kurangiStok(int jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah harus lebih dari 0!");
        } else if (jumlah > stok) {
            System.out.println("Stok tidak mencukupi!");
        } else {
            stok -= jumlah;
            System.out.println("Stok berhasil dikurangi!");
        }
    }
}
