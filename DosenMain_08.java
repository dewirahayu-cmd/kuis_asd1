import java.util.Scanner;

public class DosenMain_08 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan jumlah dosen: ");
        int jumlah = Integer.parseInt(scanner.nextLine());

        Dosen_08[] arrayDosen = new Dosen_08[jumlah];

        for (int i = 0; i < jumlah; i++) {
            System.out.println("\nMasukkan Data Dosen ke-" + (i + 1));
            System.out.print("NIDN: ");
            String nidn = scanner.nextLine();
            System.out.print("Nama: ");
            String nama = scanner.nextLine();
            System.out.print("Tahun Masuk: ");
            int tahunMasuk = Integer.parseInt(scanner.nextLine());
            System.out.print("Jenjang Pendidikan : ");
            String jenjang = scanner.nextLine();
            System.out.print("Program Studi: ");
            String prodi = scanner.nextLine();
            System.out.print("Jenis Kelamin: ");
            String jk = scanner.nextLine();
            System.out.print("Usia: ");
            int usia = Integer.parseInt(scanner.nextLine());
            System.out.println("-------------------------------");

            arrayDosen[i] = new Dosen_08(nidn, nama, tahunMasuk, jenjang, prodi, jk, usia);
        }

        System.out.println("\n----- INFO SEMUA DOSEN -----");
        for (int i = 0; i < jumlah; i++) {
            arrayDosen[i].tampilkanInfo();
        }
        
        boolean lanjut = true;
        while (lanjut) {
            System.out.println("\n----- MENU UBAH DATA DOSEN -----");
            System.out.println("1. Ubah Prodi");
            System.out.println("2. Ubah Jenjang Pendidikan");
            System.out.println("3. Selesai");
            System.out.print("Pilih menu: ");
            int menu = Integer.parseInt(scanner.nextLine());

            switch (menu) {
                case 1:
                    System.out.print("Masukkan nomor dosen yang ingin diubah prodinya (1-" + jumlah + "): ");
                    int indexProdi = Integer.parseInt(scanner.nextLine()) - 1;
                    if (indexProdi >= 0 && indexProdi < jumlah) {
                        System.out.print("Masukkan prodi baru untuk " + arrayDosen[indexProdi].nama + ": ");
                        String prodiBaru = scanner.nextLine();
                        arrayDosen[indexProdi].ubahProdi(prodiBaru);
                        arrayDosen[indexProdi].tampilkanInfo();
                    } else {
                        System.out.println("[ERROR] Nomor dosen tidak valid.");
                    }
                    break;

                case 2:
                    System.out.print("Masukkan nomor dosen yang ingin diubah jenjang pendidikannya (1-" + jumlah + "): ");
                    int indexJenjang = Integer.parseInt(scanner.nextLine()) - 1;
                    if (indexJenjang >= 0 && indexJenjang < jumlah) {
                        System.out.print("Masukkan jenjang pendidikan baru untuk " + arrayDosen[indexJenjang].nama + ": ");
                        String jenjangBaru = scanner.nextLine();
                        arrayDosen[indexJenjang].ubahPendidikan(jenjangBaru);
                        arrayDosen[indexJenjang].tampilkanInfo();
                    } else {
                        System.out.println("[ERROR] Nomor dosen tidak valid.");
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

        scanner.close();
    }
}