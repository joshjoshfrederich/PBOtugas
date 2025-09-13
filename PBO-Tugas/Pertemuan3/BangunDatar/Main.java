package Pertemuan3.BangunDatar;
public class Main {
    public static void main(String[] args) {
        Persegi persegi = new Persegi(5);
        PersegiPanjang pp = new PersegiPanjang(4, 6);
        Segitiga segitiga = new Segitiga(4, 7);
        Lingkaran lingkaran = new Lingkaran(3);
        JajarGenjang jg = new JajarGenjang(5, 8);
        BelahKetupat bk = new BelahKetupat(6, 4);
        LayangLayang ll = new LayangLayang(7, 3);
        Trapesium trapesium = new Trapesium(4, 6, 5);

        System.out.println("Luas Persegi: " + persegi.hitungLuas());
        System.out.println("Luas Persegi Panjang: " + pp.hitungLuas());
        System.out.println("Luas Segitiga: " + segitiga.hitungLuas());
        System.out.println("Luas Lingkaran: " + lingkaran.hitungLuas());
        System.out.println("Luas Jajar Genjang: " + jg.hitungLuas());
        System.out.println("Luas Belah Ketupat: " + bk.hitungLuas());
        System.out.println("Luas Layang-Layang: " + ll.hitungLuas());
        System.out.println("Luas Trapesium: " + trapesium.hitungLuas());
    }
}
