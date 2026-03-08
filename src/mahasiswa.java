class Mahasiswa {
    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;

    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    public double getIpk() {
        return ipk;
    }

    public void setIpk(double ipk) {
        this.ipk = ipk;
    }

    public String getNim() {
        return nim;
    }

    public void updateIpk(double ipkBaru) {
        this.ipk = ipkBaru;
    }

    public String cekKelulusan() {
        return (this.ipk >= 3.00) ? "Lulus" : "Belum Lulus";
    }

    public String hitungPredikat() {
        if (ipk >= 3.75)
            return "Dengan Pujian";
        else if (ipk >= 3.50)
            return "Sangat Memuaskan";
        else if (ipk >= 3.00)
            return "Memuaskan";
        else
            return "Perlu Perbaikan";
    }

    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Jurusan: " + jurusan);
        System.out.printf("IPK: %.2f\n", ipk);
        System.out.println("Status: " + cekKelulusan());
        System.out.println("Predikat: " + hitungPredikat());
        System.out.println("---------------------------");
    }
}