public class Dosen_08 {

    String nidn;
    String nama;
    int tahunMasuk;
    String jenjangPendidikan;
    String prodi;
    String jenisKelamin;
    int usia;

    public Dosen_08(String nidn, String nama, int tahunMasuk, String jenjangPendidikan, String prodi, String jenisKelamin, int usia) {
        this.nidn = nidn;
        this.nama = nama;
        this.tahunMasuk = tahunMasuk;
        this.jenjangPendidikan = jenjangPendidikan;
        this.prodi = prodi;
        this.jenisKelamin = jenisKelamin;
        this.usia = usia;
    }

    public void tampilkanInfo() {
        System.out.println("---------- Info Dosen ----------");
        System.out.println("NIDN: " + nidn);
        System.out.println("Nama: " + nama);
        System.out.println("Jenis Kelamin: " + jenisKelamin);
        System.out.println("Usia: " + usia + " tahun");
        System.out.println("Tahun Masuk: " + tahunMasuk);
        System.out.println("Jenjang Pendidikan: " + jenjangPendidikan);
        System.out.println("Program Studi: " + prodi);
        System.out.println("--------------------------------");
    }

    public void ubahProdi(String prodiBaru) {
        System.out.println("[INFO] Prodi " + nama + " diubah dari '" + this.prodi + "' menjadi '" + prodiBaru + "'");
        this.prodi = prodiBaru;
    }

    public void ubahPendidikan(String jenjangBaru) {
        System.out.println("[INFO] Jenjang pendidikan " + nama + " diubah dari '" + this.jenjangPendidikan + "' menjadi '" + jenjangBaru + "'");
        this.jenjangPendidikan = jenjangBaru;
    }
}