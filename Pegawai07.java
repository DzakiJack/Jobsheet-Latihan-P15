
import java.util.Scanner;

public class Pegawai07 {

    public static int cariJamTerbanyak(int[] jamKerja) {
        int terbesar = jamKerja[0];

        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > terbesar) {
                terbesar = jamKerja[i];
            }
        }

        return terbesar;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== REKAP JAM KERJA PEGAWAI ===");

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        if (jumlahPegawai <= 0) {
            System.out.println("Jumlah pegawai harus lebih dari 0.");
            sc.close();
            return;
        }

        String[] nama = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];
        int[] totalPerHari = new int[5];

        for (int i = 0; i < jumlahPegawai; i++) {

            System.out.println("\nPegawai ke-" + (i + 1));

            System.out.print("Nama pegawai: ");
            nama[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {

                while (true) {
                    System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                    int jam = sc.nextInt();

                    if (jam >= 0 && jam <= 12) {
                        jamKerja[i][j] = jam;
                        totalPerHari[j] += jam;
                        break;
                    } else {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                }
            }

            sc.nextLine();
        }

        System.out.println("\n=== HASIL REKAP PEGAWAI ===");

        for (int i = 0; i < jumlahPegawai; i++) {

            int totalJam = 0;

            for (int j = 0; j < 5; j++) {
                totalJam += jamKerja[i][j];
            }

            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);

            String status = tentukanStatusLembur(totalJam);

            System.out.println("\nNama Pegawai    : " + nama[i]);
            System.out.println("Total Jam Kerja : " + totalJam);
            System.out.println("Jam Terbanyak   : " + jamTerbanyak);
            System.out.println("Status          : " + status);
        }

        System.out.println("\n=== TOTAL JAM KERJA PER HARI ===");

        int hariTertinggi = 0;

        for (int j = 0; j < 5; j++) {

            System.out.println("Hari ke-" + (j + 1) + ": " + totalPerHari[j]);

            if (totalPerHari[j] > totalPerHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }

        System.out.println("\nHari dengan total jam kerja tertinggi: Hari ke-"
                + (hariTertinggi + 1));

        System.out.println("Total jam kerja: " + totalPerHari[hariTertinggi]);

        sc.close();
    }
}
