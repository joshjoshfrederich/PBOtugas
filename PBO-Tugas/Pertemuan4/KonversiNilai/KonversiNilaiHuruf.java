package Pertemuan4.KonversiNilai;

class KonversiNilaiHuruf {
    public String konversi(int nilai) {
        if (nilai > 80 && nilai <= 100) {
            return "A";
        } else if (nilai > 70 && nilai <= 80) {
            return "B";
        } else if (nilai > 55 && nilai <= 70) {
            return "C";
        } else if (nilai > 50 && nilai <= 55) {
            return "D";
        } else {
            return "E";
        }
    }
}
