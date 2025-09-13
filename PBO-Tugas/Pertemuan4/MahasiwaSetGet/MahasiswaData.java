package Pertemuan4.MahasiwaSetGet;

class MahasiswaData {
    private String nama;
    private String nim;
    private String alamat;
    private String jenisKelamin;
    private int jumlahSKS;
    private String dosenWali;
    private int semester;

    // Setter
    public void setNama(String nama) { this.nama = nama; }
    public void setNim(String nim) { this.nim = nim; }
    public void setAlamat(String alamat) { this.alamat = alamat; }
    public void setJenisKelamin(String jenisKelamin) { this.jenisKelamin = jenisKelamin; }
    public void setJumlahSKS(int jumlahSKS) { this.jumlahSKS = jumlahSKS; }
    public void setDosenWali(String dosenWali) { this.dosenWali = dosenWali; }
    public void setSemester(int semester) { this.semester = semester; }

    // Getter
    public String getNama() { return nama; }
    public String getNim() { return nim; }
    public String getAlamat() { return alamat; }
    public String getJenisKelamin() { return jenisKelamin; }
    public int getJumlahSKS() { return jumlahSKS; }
    public String getDosenWali() { return dosenWali; }
    public int getSemester() { return semester; }
}
