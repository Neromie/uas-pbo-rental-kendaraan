import java.time.LocalDate;

// Satu transaksi sewa: siapa yang nyewa, kendaraan apa, berapa hari.
// Alurnya: dibuat (DISEWA) -> prosesPengembalian (DIKEMBALIKAN) -> selesaikanPembayaran (LUNAS)
public class Transaksi {
    // static biar counter-nya dipakai bareng semua transaksi (TRX001, TRX002, ...)
    private static int counter = 1;

    private String idTransaksi;
    private Pelanggan pelanggan;
    private Kendaraan kendaraan;
    private LocalDate tanggalSewa;
    private int lamaSewa;
    private int hariTelat;
    private double denda;
    private StatusTransaksi status;
    private Struk struk; // masih null sampai lunas

    public Transaksi(Pelanggan pelanggan, Kendaraan kendaraan, int lamaSewa) {
        if (lamaSewa <= 0) {
            throw new IllegalArgumentException("Lama sewa minimal 1 hari");
        }
        this.idTransaksi = String.format("TRX%03d", counter++);
        this.pelanggan = pelanggan;
        this.kendaraan = kendaraan;
        this.lamaSewa = lamaSewa;
        this.tanggalSewa = LocalDate.now();
        this.status = StatusTransaksi.DISEWA;
    }

    // rumusnya ikut jenis kendaraan (motor/mobil), jadi ga perlu if-else di sini
    public double getBiayaSewa() {
        return kendaraan.hitungBiaya(lamaSewa);
    }

    public void prosesPengembalian(int hariPemakaian) {
        if (status != StatusTransaksi.DISEWA) {
            throw new IllegalStateException("Transaksi " + idTransaksi + " sudah dikembalikan");
        }
        if (hariPemakaian <= 0) {
            throw new IllegalArgumentException("Hari pemakaian minimal 1");
        }
        // kalau balikin lebih cepat, telatnya 0 (bukan minus)
        this.hariTelat = Math.max(0, hariPemakaian - lamaSewa);
        this.denda = kendaraan.hitungDenda(hariTelat);
        this.status = StatusTransaksi.DIKEMBALIKAN;
    }

    public double getTotalBayar() {
        return getBiayaSewa() + denda;
    }

    // metode bisa tunai atau transfer, tinggal panggil bayar()
    public boolean selesaikanPembayaran(Pembayaran metode) {
        if (status == StatusTransaksi.DISEWA) {
            throw new IllegalStateException("Kendaraan belum dikembalikan");
        }
        if (status == StatusTransaksi.LUNAS) {
            throw new IllegalStateException("Transaksi " + idTransaksi + " sudah lunas");
        }
        if (!metode.bayar(getTotalBayar())) {
            return false;
        }
        // struk dibuat di sini setelah bayar berhasil
        this.struk = new Struk(this, metode);
        this.status = StatusTransaksi.LUNAS;
        return true;
    }

    // satu baris buat ditampilkan di menu riwayat
    public String ringkasan() {
        return String.format("%-6s | %-12s | %-18s | %2d hari | Rp%,11.0f | %s",
                idTransaksi, pelanggan.getNama(), kendaraan.getMerk(), lamaSewa,
                getTotalBayar(), status);
    }

    // getter aja, datanya cuma boleh berubah lewat method di atas
    public String getIdTransaksi() {
        return idTransaksi;
    }

    public Pelanggan getPelanggan() {
        return pelanggan;
    }

    public Kendaraan getKendaraan() {
        return kendaraan;
    }

    public LocalDate getTanggalSewa() {
        return tanggalSewa;
    }

    public int getLamaSewa() {
        return lamaSewa;
    }

    public int getHariTelat() {
        return hariTelat;
    }

    public double getDenda() {
        return denda;
    }

    public StatusTransaksi getStatus() {
        return status;
    }

    public Struk getStruk() {
        return struk;
    }
}
