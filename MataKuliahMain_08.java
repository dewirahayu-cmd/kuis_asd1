import java.util.Scanner;

public class MataKuliahMain_08 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan jumlah mata kuliah: ");
        int jumlahMK = Integer.parseInt(scanner.nextLine());

        MataKuliah_08[] arrayMK = new MataKuliah_08[jumlahMK];

        for (int i = 0; i < jumlahMK; i++) {
            System.out.println("\n--- Input Data Mata Kuliah ke-" + (i + 1) + " ---");
            System.out.print("Kode MK: ");
            String kodeMK = scanner.nextLine();
            System.out.print("Nama MK: ");
            String namaMK = scanner.nextLine();
            System.out.print("SKS: ");
            int sks = Integer.parseInt(scanner.nextLine());

            arrayMK[i] = new MataKuliah_08(kodeMK, namaMK, sks);

            System.out.print("Masukkan jumlah dosen pengampu: ");
            int jumlahDosen = Integer.parseInt(scanner.nextLine());

            for (int j = 0; j < jumlahDosen; j++) {
                System.out.println("\nMasukkan Data Dosen ke-" + (j + 1));
                System.out.print("NIDN: ");
                String nidn = scanner.nextLine();
                System.out.print("Nama: ");
                String nama = scanner.nextLine();
                System.out.print("Tahun Masuk: ");
                int tahunMasuk = Integer.parseInt(scanner.nextLine());
                System.out.print("Jenjang Pendidikan: ");
                String jenjang = scanner.nextLine();
                System.out.print("Program Studi: ");
                String prodi = scanner.nextLine();
                System.out.print("Jenis Kelamin: ");
                String jk = scanner.nextLine();
                System.out.print("Usia: ");
                int usia = Integer.parseInt(scanner.nextLine());
                System.out.println("-------------------------------");

                arrayMK[i].tambahDosen(new Dosen_08(nidn, nama, tahunMasuk, jenjang, prodi, jk, usia));
            }
        }

        System.out.println("\n===== INFO SEMUA MATA KULIAH =====");
        for (int i = 0; i < jumlahMK; i++) {
            arrayMK[i].tampilkanInfo();
        }

        boolean lanjut = true;
        while (lanjut) {
            System.out.println("\n----- MENU UBAH MATA KULIAH -----");
            System.out.println("1. Ubah Nama Mata Kuliah");
            System.out.println("2. Ubah SKS");
            System.out.println("3. Selesai");
            System.out.print("Pilih menu: ");
            int menu = Integer.parseInt(scanner.nextLine());

            switch (menu) {
                case 1:
                    System.out.print("Pilih nomor mata kuliah yang ingin diubah namanya (1-" + jumlahMK + "): ");
                    int indexNama = Integer.parseInt(scanner.nextLine()) - 1;
                    if (indexNama >= 0 && indexNama < jumlahMK) {
                        System.out.print("Masukkan nama MK baru: ");
                        String namaBaru = scanner.nextLine();
                        arrayMK[indexNama].ubahNamaMK(namaBaru);
                        arrayMK[indexNama].tampilkanInfo();
                    } else {
                        System.out.println("[ERROR] Nomor mata kuliah tidak valid.");
                    }
                    break;

                case 2:
                    System.out.print("Pilih nomor mata kuliah yang ingin diubah SKS-nya (1-" + jumlahMK + "): ");
                    int indexSKS = Integer.parseInt(scanner.nextLine()) - 1;
                    if (indexSKS >= 0 && indexSKS < jumlahMK) {
                        System.out.print("Masukkan SKS baru: ");
                        int sksBaru = Integer.parseInt(scanner.nextLine());
                        arrayMK[indexSKS].ubahSKS(sksBaru);
                        arrayMK[indexSKS].tampilkanInfo();
                    } else {
                        System.out.println("[ERROR] Nomor mata kuliah tidak valid.");
                    }
                    break;

                case 3:
                    lanjut = false;
                    System.out.println("Selesai.");
                    break;

                default:
                    System.out.println("[ERROR] Pilihan tidak valid.");
            }
        }

        System.out.println("\n===== INFO AKHIR SEMUA MATA KULIAH =====");
        for (int i = 0; i < jumlahMK; i++) {
            arrayMK[i].tampilkanInfo();
        }

        scanner.close();
    }
}