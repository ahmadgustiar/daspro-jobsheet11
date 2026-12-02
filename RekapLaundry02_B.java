
import java.util.Scanner;

public class RekapLaundry02_B {

    static void inputLayananDanHarga(Scanner in, String[] nama, int[] harga) {
        for (int i = 0; i < nama.length; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + "   : ");
            nama[i] = in.nextLine();
            System.out.print("Harga per kg " + nama[i] + ": ");
            harga[i] = Integer.parseInt(in.nextLine().trim());
        }
    }

    static int[][] inputData(Scanner in, String[] nama, int jumlahHari) {
        int[][] data = new int[nama.length][jumlahHari];
        for (int i = 0; i < nama.length; i++) {
            for (int j = 0; j < jumlahHari; j++) {
                System.out.print("Berat " + nama[i] + " Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = in.nextInt();
            }
        }
        return data;
    }

    static void tampilTabel(int[][] data, String[] nama, int[] harga) {
        System.out.printf("%-14s %-10s", "Layanan", "Harga/kg");
        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%10s", "Hari ke-" + (j + 1));
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-14s %-10d", nama[i], harga[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%10d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void layananTertinggi(int[][] data, String[] nama) {
        int idxMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("Layanan dengan total cucian tertinggi: " + nama[idxMax]
                + " (" + totalPerLayanan(data, idxMax) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxMax = 0;
        int totalMax = -1;
        for (int j = 0; j < data[0].length; j++) {
            int total = 0;
            for (int i = 0; i < data.length; i++) {
                total += data[i][j];
            }
            if (total > totalMax) {
                totalMax = total;
                idxMax = j;
            }
        }
        return idxMax;
    }

    static void hitungPendapatan(int[][] data, String[] nama, int[] harga) {
        long totalSemua = 0;
        for (int i = 0; i < data.length; i++) {
            long pendapatan = (long) totalPerLayanan(data, i) * harga[i];
            totalSemua += pendapatan;
            System.out.printf("Pendapatan %-13s: Rp%,d%n", nama[i], pendapatan);
        }
        System.out.printf("Total pendapatan %d hari  : Rp%,d%n", data[0].length, totalSemua);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Jumlah layanan: ");
        int jumlahLayanan = in.nextInt();
        System.out.print("Jumlah hari   : ");
        int jumlahHari = in.nextInt();
        in.nextLine(); // buang sisa enter

        String[] nama = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];
        inputLayananDanHarga(in, nama, harga);

        int[][] data = inputData(in, nama, jumlahHari);

        System.out.println("\n===== REKAP BERAT CUCIAN (kg) =====");
        tampilTabel(data, nama, harga);

        System.out.println("\n===== TOTAL PER LAYANAN =====");
        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.println(nama[i] + " : " + totalPerLayanan(data, i) + " kg");
        }

        System.out.println();
        layananTertinggi(data, nama);
        System.out.println("Hari tersibuk: Hari ke-" + (hariTersibuk(data) + 1));

        System.out.println("\n===== PENDAPATAN =====");
        hitungPendapatan(data, nama, harga);

        in.close();
    }
}