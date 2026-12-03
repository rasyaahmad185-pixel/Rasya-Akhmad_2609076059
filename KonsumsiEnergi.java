import java.util.Locale;
import java.util.Scanner;

public class KonsumsiEnergi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        input.useLocale(Locale.US); // agar angka desimal ditulis dengan titik, misal 2.5
        Locale id = Locale.forLanguageTag("id-ID");

        final int TARIF = 1500; // asumsi tarif listrik per kWh (Rp)

        System.out.println("==========================================");
        System.out.println("  KONSUMSI ENERGI PERALATAN RUMAH TANGGA");
        System.out.println("==========================================");
        System.out.println("1. AC");
        System.out.println("2. Kulkas");
        System.out.println("3. Televisi");
        System.out.println("4. Kipas Angin");
        System.out.println("5. Setrika");

        System.out.print("Pilih peralatan (1-5): ");
        int pilihan = input.nextInt();

        if (pilihan < 1 || pilihan > 5) {
            System.out.println("Pilihan tidak valid!");
        } else {
            System.out.print("Lama pemakaian per hari (jam): ");
            double jam = input.nextDouble();

            if (jam <= 0 || jam > 24) {
                System.out.println("Jam pemakaian tidak valid! Harus 0 < jam <= 24.");
            } else {
                System.out.print("Jumlah hari pemakaian dalam sebulan: ");
                int hari = input.nextInt();

                if (hari < 1 || hari > 31) {
                    System.out.println("Jumlah hari tidak valid! Harus 1 - 31 hari.");
                } else {
                    String nama;
                    int daya;

                    // Penentuan daya berdasarkan peralatan
                    if (pilihan == 1) {
                        nama = "AC";
                        daya = 400;
                    } else if (pilihan == 2) {
                        nama = "Kulkas";
                        daya = 150;
                    } else if (pilihan == 3) {
                        nama = "Televisi";
                        daya = 100;
                    } else if (pilihan == 4) {
                        nama = "Kipas Angin";
                        daya = 50;
                    } else {
                        nama = "Setrika";
                        daya = 350;
                    }

                    // Hitung energi (kWh) dan biaya
                    double energi = daya * jam * hari / 1000;
                    double biaya = energi * TARIF;

                    // Tentukan kategori konsumsi
                    String kategori;
                    if (energi <= 30) {
                        kategori = "Hemat";
                    } else if (energi <= 100) {
                        kategori = "Sedang";
                    } else {
                        kategori = "Boros";
                    }

                    // Cetak laporan
                    System.out.println();
                    System.out.println("==========================================");
                    System.out.println("        LAPORAN KONSUMSI ENERGI");
                    System.out.println("==========================================");
                    System.out.println("Peralatan        : " + nama);
                    System.out.println("Daya             : " + daya + " W");
                    System.out.println(String.format(id, "Pemakaian        : %s jam/hari x %d hari",
                            (jam == (int) jam) ? String.valueOf((int) jam) : String.valueOf(jam), hari));
                    System.out.println(String.format(id, "Energi per bulan : %.2f kWh", energi));
                    System.out.println(String.format(id, "Tarif            : Rp%,d/kWh", TARIF));
                    System.out.println("------------------------------------------");
                    System.out.println(String.format(id, "Biaya per bulan  : Rp%,.0f", biaya));
                    System.out.println("Kategori         : " + kategori);
                    System.out.println("==========================================");
                }
            }
        }
        input.close();
    }
}