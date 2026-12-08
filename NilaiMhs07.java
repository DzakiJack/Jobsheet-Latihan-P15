
import java.util.Scanner;

public class NilaiMhs07 {

    public static double hitungNilaiAkhir(
            double kuis, double uts, double uas, double rataTugas) {

        double na = (0.35 * kuis)
                  + (0.15 * uts)
                  + (0.30 * uas)
                  + (0.20 * rataTugas);

        return na;
    }

    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static double inputNilai(Scanner sc, String keterangan) {
        double nilai;

        while (true) {
            System.out.print(keterangan);
            nilai = sc.nextDouble();

            if (nilai >= 0 && nilai <= 100) {
                return nilai;
            } else {
                System.out.println("Nilai tidak valid, masukkan ulang!");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;

        String tambah;

        System.out.println("=== REKAP NILAI MAHASISWA ===");

        do {
            jumlahMahasiswa++;

            System.out.println("\nMahasiswa ke-" + jumlahMahasiswa);

            System.out.print("Nama mahasiswa: ");
            String nama = sc.nextLine();

            double kuis = inputNilai(sc, "Nilai Kuis: ");
            double uts = inputNilai(sc, "Nilai UTS: ");
            double uas = inputNilai(sc, "Nilai UAS: ");

            double totalTugas = 0;

            for (int i = 0; i < 5; i++) {
                double nilaiTugas = inputNilai(
                        sc, "Nilai Tugas ke-" + (i + 1) + ": ");

                totalTugas += nilaiTugas;
            }

            double rataTugas = totalTugas / 5;

            double na = hitungNilaiAkhir(
                    kuis, uts, uas, rataTugas);

            String status = tentukanStatus(na);

            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.println("\n=== HASIL NILAI MAHASISWA ===");
            System.out.println("Nama Mahasiswa : " + nama);
            System.out.println("Rata-rata Tugas: " + rataTugas);
            System.out.println("Nilai Akhir    : " + na);
            System.out.println("Status         : " + status);

            System.out.print("\nTambah mahasiswa? (y/t): ");
            tambah = sc.next();

        } while (tambah.equalsIgnoreCase("y"));

        System.out.println("\n=== REKAP AKHIR MAHASISWA ===");
        System.out.println("Jumlah Mahasiswa    : " + jumlahMahasiswa);
        System.out.println("Jumlah Lulus         : " + jumlahLulus);
        System.out.println("Jumlah Tidak Lulus   : " + jumlahTidakLulus);

        sc.close();
    }
}
