
public class PengunjungCafeNoAbsen {

    // Pertanyaan 2a: versi for-each
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    // Pertanyaan 3: nomorMeja + varargs (varargs harus paling akhir)
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Meja nomor " + nomorMeja + " - Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    // Pertanyaan 4
    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }

    public static void main(String[] args) {
        daftarPengunjung("Ali", "Budi", "Citra");
        daftarPengunjung("Andi");
        daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");

        System.out.println("\n--- tanpa argumen ---");
        daftarPengunjung();

        System.out.println("\n--- dikirim sebagai array ---");
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(tamu);

        System.out.println("\n--- dengan nomor meja ---");
        daftarPengunjung(5, "Ali", "Budi");

        System.out.println("\n--- hitungTotalBelanja ---");
        System.out.println("1 argumen : " + hitungTotalBelanja(15000));
        System.out.println("3 argumen : " + hitungTotalBelanja(15000, 20000, 22000));
        System.out.println("5 argumen : " + hitungTotalBelanja(15000, 20000, 22000, 12000, 10000));
    }
}