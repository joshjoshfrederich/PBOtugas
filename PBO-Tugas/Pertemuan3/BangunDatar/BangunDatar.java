package Pertemuan3.BangunDatar;
// Tidak ada class yang public, jadi boleh semua dalam satu file
class Persegi {
    private double sisi;
    public Persegi(double sisi) { this.sisi = sisi; }
    public double hitungLuas() { return sisi * sisi; }
}

class PersegiPanjang {
    private double panjang, lebar;
    public PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }
    public double hitungLuas() { return panjang * lebar; }
}

class Segitiga {
    private double alas, tinggi;
    public Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
    public double hitungLuas() { return 0.5 * alas * tinggi; }
}

class Lingkaran {
    private double jari;
    public Lingkaran(double jari) { this.jari = jari; }
    public double hitungLuas() { return Math.PI * jari * jari; }
}

class JajarGenjang {
    private double alas, tinggi;
    public JajarGenjang(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
    public double hitungLuas() { return alas * tinggi; }
}

class BelahKetupat {
    private double d1, d2;
    public BelahKetupat(double d1, double d2) {
        this.d1 = d1;
        this.d2 = d2;
    }
    public double hitungLuas() { return 0.5 * d1 * d2; }
}

class LayangLayang {
    private double d1, d2;
    public LayangLayang(double d1, double d2) {
        this.d1 = d1;
        this.d2 = d2;
    }
    public double hitungLuas() { return 0.5 * d1 * d2; }
}

class Trapesium {
    private double a, b, tinggi;
    public Trapesium(double a, double b, double tinggi) {
        this.a = a;
        this.b = b;
        this.tinggi = tinggi;
    }
    public double hitungLuas() { return 0.5 * (a + b) * tinggi; }
}
