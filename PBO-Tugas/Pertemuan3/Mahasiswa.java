package Pertemuan3;
class Mahasiswa {
    String nama;
    String nim;
    int angkatan;
    String alamat;
    String dosenWali;
    String jenisKelamin;

    void tampilkan() {
        System.out.println("===== DATA MAHASISWA =====");
        System.out.println("Nama         : " + nama);
        System.out.println("NIM          : " + nim);
        System.out.println("Angkatan     : " + angkatan);
        System.out.println("Alamat       : " + alamat);
        System.out.println("Dosen Wali   : " + dosenWali);
        System.out.println("Jenis Kelamin: " + jenisKelamin);
        System.out.println();
    }
}

class MataKuliah {
    String nama;
    String kode;
    String dosenPengampu;
    String kelas;
    int semester;

    void tampilkan() {
        System.out.println("===== DATA MATA KULIAH =====");
        System.out.println("Nama MK        : " + nama);
        System.out.println("Kode MK        : " + kode);
        System.out.println("Dosen Pengampu : " + dosenPengampu);
        System.out.println("Kelas          : " + kelas);
        System.out.println("Semester       : " + semester);
        System.out.println();
    }
}
