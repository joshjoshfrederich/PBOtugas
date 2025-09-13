package Pertemuan3;
public class MainApp {
    public static void main(String[] args) {
        // Mahasiswa
        Mahasiswa mhs = new Mahasiswa();
        mhs.nama = "Riyarakhma Febriana";
        mhs.nim = "21120123140168";
        mhs.angkatan = 2023;
        mhs.alamat = "Kalipancur";
        mhs.dosenWali = "Pak Arseto";
        mhs.jenisKelamin = "Perempuan";
        mhs.tampilkan();

        // MataKuliah
        MataKuliah mk = new MataKuliah();
        mk.nama = "Matematika Diskrit";
        mk.kode = "TSK1624205";
        mk.dosenPengampu = "Dr. Oky Dwi Nurhayati, S.T., M.T.";
        mk.kelas = "A";
        mk.semester = 4;
        mk.tampilkan();

        }
    }
