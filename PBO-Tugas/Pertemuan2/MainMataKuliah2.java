package Pertemuan2;
// Class pertama
class MataKuliahSemester5 {
    String Teori1;
    String Praktikum1;

    MataKuliahSemester5(String teori, String praktikum) {
        this.Teori1 = teori;
        this.Praktikum1 = praktikum;
    }

    void tampilkan() {
        System.out.println("Semester 5:");
        System.out.println(" - Teori    : " + Teori1);
        System.out.println(" - Praktikum: " + Praktikum1);
    }
}

// Class kedua
class MataKuliahSemester6 {
    String Teori2;
    String Praktikum2;

    MataKuliahSemester6(String teori, String praktikum) {
        this.Teori2 = teori;
        this.Praktikum2 = praktikum;
    }

    void tampilkan() {
        System.out.println("Semester 2:");
        System.out.println(" - Teori    : " + Teori2);
        System.out.println(" - Praktikum: " + Praktikum2);
    }
}

// Main class untuk menjalankan
public class MainMataKuliah2 {
    public static void main(String[] args) {
        MataKuliahSemester5 smt1 = new MataKuliahSemester5("Elektronika Dasar", "Praktikum Elektronika Dasar");
        MataKuliahSemester6 smt2 = new MataKuliahSemester6("Sistem Digital", "Praktikum Sistem Digital");

        smt1.tampilkan();
        smt2.tampilkan();
    }
}
