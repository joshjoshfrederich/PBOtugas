package Pertemuan4.NilaiUjian;

class NilaiUjianCheck {
    public String cekIfElse(int nilai) {
        if (nilai > 65) {
            return "Lulus";
        } else {
            return "Tidak Lulus";
        }
    }

    public String cekSwitchCase(int nilai) {
        int status = (nilai > 65) ? 1 : 0;
        switch (status) {
            case 1:
                return "Lulus";
            default:
                return "Tidak Lulus";
        }
    }
}
