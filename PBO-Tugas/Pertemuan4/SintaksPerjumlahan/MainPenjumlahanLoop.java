package Pertemuan4.SintaksPerjumlahan;

public class MainPenjumlahanLoop {
    public static void main(String[] args) {
        PenjumlahanLoop jumlah = new PenjumlahanLoop(5, 10, 15);

        // for
        for (int i = 0; i < 1; i++) {
            System.out.println("Penjumlahan (for): " + jumlah.hitung());
        }

        // while
        int i = 0;
        while (i < 1) {
            System.out.println("Penjumlahan (while): " + jumlah.hitung());
            i++;
        }

        // do...while
        int j = 0;
        do {
            System.out.println("Penjumlahan (do...while): " + jumlah.hitung());
            j++;
        } while (j < 1);
    }
}
