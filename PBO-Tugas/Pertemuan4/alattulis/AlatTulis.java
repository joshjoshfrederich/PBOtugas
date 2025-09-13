package Pertemuan4.alattulis;
class AlatTulis {
    private String nama;
    private int stok;
    private int hargaSatuan;
    private int hargaTotal;

    // Setter
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setStok(int stok) {
        this.stok = stok;
        hitungHargaTotal();
    }

    public void setHargaSatuan(int hargaSatuan) {
        this.hargaSatuan = hargaSatuan;
        hitungHargaTotal();
    }

    // Getter
    public String getNama() {
        return nama;
    }

    public int getStok() {
        return stok;
    }

    public int getHargaSatuan() {
        return hargaSatuan;
    }

    public int getHargaTotal() {
        return hargaTotal;
    }

    // Hitung harga total otomatis
    private void hitungHargaTotal() {
        this.hargaTotal = stok * hargaSatuan;
    }
}

