public class MataKuliah_08 {

    String kodeMK;
    String namaMK;
    int sks;
    Dosen_08[] dosenPengampu;

    int jumlahDosen;
    private static final int MAX_DOSEN = 10;
    private static final int MIN_SKS   = 2;

    public MataKuliah_08(String kodeMK, String namaMK, int sks) {
        this.kodeMK = kodeMK;
        this.namaMK = namaMK;
        this.sks = sks;
        this.dosenPengampu = new Dosen_08[MAX_DOSEN];
        this.jumlahDosen = 0;
    }

    public void tampilkanInfo() {
        System.out.println("-------- Info Mata Kuliah --------");
        System.out.println("Kode MK: " + kodeMK);
        System.out.println("Nama MK: " + namaMK);
        System.out.println("SKS: " + sks);
        System.out.println("Jumlah Dosen Pengampu: " + jumlahDosen);
        
        if (jumlahDosen > 0) {
            System.out.println("--- Dosen Pengampu ---");
            for (int i = 0; i < jumlahDosen; i++) {
                System.out.println("  " + (i + 1) + ". " + dosenPengampu[i].nama
                        + " (" + dosenPengampu[i].nidn + ") - " + dosenPengampu[i].jenjangPendidikan);
            }
        }
        System.out.println("-------------------------------");
    }

    public void ubahNamaMK(String namaMKBaru) {
        System.out.println("[INFO] Nama MK diubah dari '" + this.namaMK + "' menjadi '" + namaMKBaru + "'");
        this.namaMK = namaMKBaru;
    }

    public void ubahSKS(int SKS) {
        if (SKS < MIN_SKS) {
            System.out.println("[ERROR] Gagal mengubah SKS. Jumlah SKS minimal adalah " + MIN_SKS
                    + ". Nilai yang dimasukkan: " + SKS);
        } else {
            System.out.println("[INFO] SKS mata kuliah '" + namaMK + "' diubah dari " + this.sks + " menjadi " + SKS);
            this.sks = SKS;
        }
    }

    public void tambahDosen(Dosen_08 dosen) {
        if (jumlahDosen >= MAX_DOSEN) {
            System.out.println("[ERROR] Kapasitas dosen pengampu sudah penuh (maks " + MAX_DOSEN + ").");
            return;
        }

        for (int i = 0; i < jumlahDosen; i++) {
            if (dosenPengampu[i].nidn.equals(dosen.nidn)) {
                System.out.println("[WARNING] Dosen " + dosen.nama + " sudah terdaftar sebagai pengampu.");
                return;
            }
        }
        dosenPengampu[jumlahDosen] = dosen;
        jumlahDosen++;
        System.out.println("[INFO] Dosen " + dosen.nama + " berhasil ditambahkan sebagai pengampu '" + namaMK + "'.");
    }
}