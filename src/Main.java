import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

// Class utama, isinya menu console.
// Main cuma ngurus input/output, logikanya semua ada di RentalService.
public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final RentalService rental = RentalService.getInstance();

    public static void main(String[] args) {
        Locale.setDefault(Locale.forLanguageTag("id-ID")); // biar format angkanya Rp1.750.000
        isiDataAwal();
        boolean jalan = true;
        try {
            while (jalan) {
                tampilkanMenu();
                int pilihan = bacaAngka("Pilih menu: ");
                try {
                    switch (pilihan) {
                        case 1 -> menuLihatKendaraan();
                        case 2 -> menuDaftarPelanggan();
                        case 3 -> menuSewa();
                        case 4 -> menuPengembalian();
                        case 5 -> menuPembayaran();
                        case 6 -> menuRiwayat();
                        case 7 -> menuSimulasiBiaya();
                        case 0 -> jalan = false;
                        default -> System.out.println("[!] Menu tidak tersedia");
                    }
                } catch (IllegalArgumentException | IllegalStateException e) {
                    System.out.println("[GAGAL] " + e.getMessage());
                }
            }
        } catch (NoSuchElementException e) {
            // input habis (misal dijalankan pakai file input), keluar aja
        }
        System.out.println("Terima kasih telah menggunakan Rental Kendaraan.");
    }

    // data contoh biar pas dijalankan udah ada isinya
    private static void isiDataAwal() {
        rental.tambahKendaraan(new Motor("L 1234 AB", "Honda Beat", 75000, 110));
        rental.tambahKendaraan(new Motor("L 5678 CD", "Yamaha NMAX", 120000, 155));
        rental.tambahKendaraan(new Mobil("L 1111 EF", "Toyota Avanza", 350000, 7));
        rental.tambahKendaraan(new Mobil("L 2222 GH", "Honda Brio", 300000, 5));
        rental.daftarPelanggan("Budi Santoso", "081234567890");
        rental.daftarPelanggan("Siti Aminah", "085678901234");
    }

    private static void tampilkanMenu() {
        System.out.println();
        System.out.println("===== RENTAL KENDARAAN =====");
        System.out.println("1. Lihat daftar kendaraan");
        System.out.println("2. Daftar pelanggan baru");
        System.out.println("3. Sewa kendaraan");
        System.out.println("4. Pengembalian kendaraan");
        System.out.println("5. Pembayaran");
        System.out.println("6. Riwayat transaksi & pendapatan");
        System.out.println("7. Simulasi biaya sewa");
        System.out.println("0. Keluar");
    }

    private static void menuLihatKendaraan() {
        System.out.println("\n--- Daftar Kendaraan ---");
        // tiap kendaraan dianggap Cetakable, jadi tinggal panggil cetak()
        for (Cetakable item : rental.getDaftarKendaraan()) {
            System.out.println(item.cetak());
        }
    }

    private static void menuDaftarPelanggan() {
        System.out.println("\n--- Daftar Pelanggan Baru ---");
        String nama = bacaTeks("Nama  : ");
        String noHp = bacaTeks("No HP : ");
        Pelanggan p = rental.daftarPelanggan(nama, noHp);
        System.out.println("[OK] Pelanggan terdaftar dengan ID " + p.getIdPelanggan());
    }

    private static void menuSewa() {
        System.out.println("\n--- Sewa Kendaraan ---");
        System.out.println("Pelanggan terdaftar:");
        for (Pelanggan p : rental.getDaftarPelanggan()) {
            System.out.println("  " + p.getIdPelanggan() + " - " + p.getNama());
        }
        List<Kendaraan> tersedia = rental.getKendaraanTersedia();
        if (tersedia.isEmpty()) {
            System.out.println("[!] Semua kendaraan sedang disewa");
            return;
        }
        System.out.println("Kendaraan tersedia:");
        for (Kendaraan k : tersedia) {
            System.out.println("  " + k.cetak());
        }
        String idPelanggan = bacaTeks("ID pelanggan : ");
        String plat = bacaTeks("Plat nomor   : ");
        int hari = bacaAngka("Lama sewa (hari): ");
        Transaksi t = rental.sewaKendaraan(idPelanggan, plat, hari);
        System.out.printf("[OK] Transaksi %s dibuat. Estimasi biaya: Rp%,.0f%n",
                t.getIdTransaksi(), t.getBiayaSewa());
    }

    private static void menuPengembalian() {
        System.out.println("\n--- Pengembalian Kendaraan ---");
        String id = bacaTeks("ID transaksi : ");
        int hariPakai = bacaAngka("Total hari pemakaian: ");
        Transaksi t = rental.kembalikanKendaraan(id, hariPakai);
        System.out.printf("[OK] Kendaraan dikembalikan. Telat %d hari, denda Rp%,.0f%n",
                t.getHariTelat(), t.getDenda());
        System.out.printf("     Total yang harus dibayar: Rp%,.0f%n", t.getTotalBayar());
    }

    private static void menuPembayaran() {
        System.out.println("\n--- Pembayaran ---");
        String id = bacaTeks("ID transaksi : ");
        Transaksi t = rental.cariTransaksi(id);
        if (t.getStatus() != StatusTransaksi.DIKEMBALIKAN) {
            System.out.println("[!] Transaksi berstatus " + t.getStatus()
                    + ", pembayaran hanya untuk kendaraan yang sudah dikembalikan");
            return;
        }
        System.out.printf("Total tagihan: Rp%,.0f%n", t.getTotalBayar());
        System.out.println("1. Tunai  2. Transfer");
        int metodePilihan = bacaAngka("Metode: ");

        Pembayaran metode; // isinya nanti tunai atau transfer, tergantung pilihan
        PembayaranTunai tunai = null; // disimpan terpisah buat nampilin kembalian
        if (metodePilihan == 1) {
            tunai = new PembayaranTunai(bacaAngka("Uang diterima: "));
            metode = tunai;
        } else if (metodePilihan == 2) {
            String bank = bacaTeks("Nama bank     : ");
            String rekening = bacaTeks("No. rekening  : ");
            metode = new PembayaranTransfer(bank, rekening);
        } else {
            System.out.println("[!] Metode tidak valid");
            return;
        }

        if (rental.prosesPembayaran(id, metode)) {
            System.out.println(t.getStruk().cetak());
            if (tunai != null) {
                System.out.printf("Kembalian   : Rp%,.0f%n", tunai.getKembalian());
            }
        } else {
            System.out.println("[GAGAL] Pembayaran ditolak (uang kurang / data rekening kosong)");
        }
    }

    private static void menuRiwayat() {
        System.out.println("\n--- Riwayat Transaksi ---");
        List<Transaksi> riwayat = rental.getDaftarTransaksi();
        if (riwayat.isEmpty()) {
            System.out.println("Belum ada transaksi.");
            return;
        }
        for (Transaksi t : riwayat) {
            System.out.println(t.ringkasan());
        }
        System.out.printf("Total pendapatan (lunas): Rp%,.0f%n", rental.hitungTotalPendapatan());
    }

    private static void menuSimulasiBiaya() {
        System.out.println("\n--- Simulasi Biaya (bukti polymorphism) ---");
        int hari = bacaAngka("Lama sewa (hari): ");
        for (Kendaraan k : rental.getDaftarKendaraan()) {
            // hitungBiaya/hitungDenda otomatis pakai rumus motor atau mobil
            System.out.printf("%-6s %-15s -> biaya Rp%,10.0f | denda/hari Rp%,8.0f%n",
                    k.getJenis(), k.getMerk(), k.hitungBiaya(hari), k.hitungDenda(1));
        }
    }

    // ---------- Helper input ----------

    private static String bacaTeks(String label) {
        System.out.print(label);
        return input.nextLine().trim();
    }

    // ngulang terus sampai yang diketik beneran angka
    private static int bacaAngka(String label) {
        while (true) {
            String teks = bacaTeks(label);
            try {
                return Integer.parseInt(teks);
            } catch (NumberFormatException e) {
                System.out.println("[!] Masukkan angka yang valid");
            }
        }
    }
}
