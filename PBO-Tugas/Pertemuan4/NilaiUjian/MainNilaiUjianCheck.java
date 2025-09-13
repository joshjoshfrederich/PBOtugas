package Pertemuan4.NilaiUjian;

import java.util.Scanner;

public class MainNilaiUjianCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        NilaiUjianCheck ujian = new NilaiUjianCheck();

        System.out.print("Masukkan nilai: ");
        int nilai = input.nextInt();

        String hasilIfElse = ujian.cekIfElse(nilai);
        String hasilSwitch = ujian.cekSwitchCase(nilai);

        System.out.println("Nilai: " + nilai + 
                        " | If-Else: " + hasilIfElse + 
                        " | Switch-Case: " + hasilSwitch);
input.close(); 

    }
}
