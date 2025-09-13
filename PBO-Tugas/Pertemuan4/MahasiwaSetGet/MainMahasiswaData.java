package Pertemuan4.MahasiwaSetGet;

public class MainMahasiswaData {
    public static void main(String[] args) {
        MahasiswaData mhs = new MahasiswaData();
        mhs.setNama("Riyarakhma Febriana");
        mhs.setNim("21120123140168");
        mhs.setAlamat("Kalipancur");
        mhs.setJenisKelamin("Perempuan");
        mhs.setJumlahSKS(96);
        mhs.setDosenWali("Pak Arseto");
        mhs.setSemester(5);

        System.out.println("Data Mahasiswa");
        System.out.println("Nama: " + mhs.getNama());
        System.out.println("NIM: " + mhs.getNim());
        System.out.println("Alamat: " + mhs.getAlamat());
        System.out.println("Jenis Kelamin: " + mhs.getJenisKelamin());
        System.out.println("Jumlah SKS: " + mhs.getJumlahSKS());
        System.out.println("Dosen Wali: " + mhs.getDosenWali());
        System.out.println("Semester: " + mhs.getSemester());
    }
}
