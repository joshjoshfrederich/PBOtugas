package Pertemuan4.KonversiNilai;

import java.util.Scanner;

public class MainKonversiNilaiHuruf {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        KonversiNilaiHuruf konversi = new KonversiNilaiHuruf();

        while (true) { // biar bisa input berkali-kali
            System.out.print("Masukkan nilai: ");
            int nilai = input.nextInt();
            System.out.println("Nilai Huruf: " + konversi.konversi(nilai));

input.close();
        }
    }
}
