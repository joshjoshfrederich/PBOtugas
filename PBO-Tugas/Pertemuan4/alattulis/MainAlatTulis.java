package Pertemuan4.alattulis;

public class MainAlatTulis {
    public static void main(String[] args) {
        AlatTulis bolpoint = new AlatTulis();
        bolpoint.setNama("Bolpoint");
        bolpoint.setStok(25);
        bolpoint.setHargaSatuan(5000);

        AlatTulis pensil = new AlatTulis();
        pensil.setNama("Pensil");
        pensil.setStok(30);
        pensil.setHargaSatuan(3000);

        // Tampilkan hasil
        System.out.println("Daftar Penjualan");
        System.out.println(bolpoint.getNama() + " | Stok: " + bolpoint.getStok() +
        " | Harga: Rp" + bolpoint.getHargaSatuan() +
        " | Total: Rp" + bolpoint.getHargaTotal());
        System.out.println(pensil.getNama() + " | Stok: " + pensil.getStok() +
        " | Harga: Rp" + pensil.getHargaSatuan() +
        " | Total: Rp" + pensil.getHargaTotal());

        int totalSemua = bolpoint.getHargaTotal() + pensil.getHargaTotal();
        System.out.println("\nTotal Uang Diterima: Rp" + totalSemua);
    }
}

