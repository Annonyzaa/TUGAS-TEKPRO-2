public class Restaurant {

    // ===== Attribute (Encapsulation) =====
    private String[] namaMakanan;
    private double[] hargaMakanan;
    private int[] stok;
    private static byte id = 0;

    // ===== Constructor =====
    public Restaurant() {
        namaMakanan = new String[10];
        hargaMakanan = new double[10];
        stok = new int[10];
    }

    // ===== Getter =====
    public String getNamaMakanan(int index) {
        return namaMakanan[index];
    }

    public double getHargaMakanan(int index) {
        return hargaMakanan[index];
    }

    public int getStok(int index) {
        return stok[index];
    }

    // ===== Jumlah Menu =====
    public int getJumlahMenu() {
        return id;
    }

    // ===== Setter dengan Validasi =====
    public void setStok(int index, int stokBaru) {
        if (stokBaru >= 0) {
            stok[index] = stokBaru;
        } else {
            System.out.println("Stok tidak boleh negatif!");
        }
    }

    // ===== Tambah Menu =====
    public void tambahMenuMakanan(String nama, double harga, int stokAwal) {
        if (stokAwal < 0) {
            System.out.println("Gagal menambahkan menu, stok tidak valid.");
            return;
        }

        namaMakanan[id] = nama;
        hargaMakanan[id] = harga;
        stok[id] = stokAwal;
        id++;
    }

    // ===== Cek Stok =====
    public boolean isOutOfStock(int index) {
        return stok[index] == 0;
    }

    // ===== Tampilkan Menu =====
    public void tampilMenuMakanan() {
        System.out.println("=== MENU RESTAURANT ===");
        for (int i = 0; i < id; i++) {
            if (!isOutOfStock(i)) {
                System.out.println(
                    (i + 1) + ". " + namaMakanan[i] +
                    " [" + stok[i] + "] \tRp. " + hargaMakanan[i]
                );
            }
        }
    }

    // ===== Fitur Pemesanan =====
    // Mengembalikan true jika pemesanan berhasil, false jika gagal
    public boolean pesanMenu(int index, int jumlah) {

        if (jumlah <= 0) {
            System.out.println("Jumlah pesanan tidak valid.");
            return false;
        }

        if (stok[index] >= jumlah) {
            stok[index] -= jumlah;
            System.out.println(
                "Pesanan berhasil: " + namaMakanan[index] +
                " sebanyak " + jumlah
            );
            return true;
        } else {
            System.out.println(
                "Pesanan ditolak! Stok " + namaMakanan[index] +
                " tidak mencukupi."
            );
            return false;
        }
    }
}
