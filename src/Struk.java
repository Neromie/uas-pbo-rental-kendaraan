import java.time.LocalDate;

// Struk / bukti bayar.
// Cuma dibuat dari dalam Transaksi waktu pembayaran berhasil (composition),
// makanya constructornya ga pakai public.
public class Struk implements Cetakable {
    private String noStruk;
    private LocalDate tanggalBayar;
    private String namaPelanggan;
    private String infoKendaraan;
    private int lamaSewa;
    private int hariTelat;
    private double biayaSewa;
    private double denda;
    private double total;
    private String metodeBayar;

    Struk(Transaksi transaksi, Pembayaran metode) {
        // datanya disalin dari transaksi pas struk dibuat
        this.noStruk = "STR-" + transaksi.getIdTransaksi();
        this.tanggalBayar = LocalDate.now();
        this.namaPelanggan = transaksi.getPelanggan().getNama();
        Kendaraan k = transaksi.getKendaraan();
        this.infoKendaraan = k.getJenis() + " " + k.getMerk() + " (" + k.getPlatNomor() + ")";
        this.lamaSewa = transaksi.getLamaSewa();
        this.hariTelat = transaksi.getHariTelat();
        this.biayaSewa = transaksi.getBiayaSewa();
        this.denda = transaksi.getDenda();
        this.total = transaksi.getTotalBayar();
        this.metodeBayar = metode.getNamaMetode();
    }

    @Override
    public String cetak() {
        String garis = "=".repeat(44);
        return garis + "\n"
                + "          STRUK RENTAL KENDARAAN\n"
                + garis + "\n"
                + String.format("No. Struk   : %s%n", noStruk)
                + String.format("Tanggal     : %s%n", tanggalBayar)
                + String.format("Pelanggan   : %s%n", namaPelanggan)
                + String.format("Kendaraan   : %s%n", infoKendaraan)
                + String.format("Lama sewa   : %d hari (telat %d hari)%n", lamaSewa, hariTelat)
                + String.format("Biaya sewa  : Rp%,.0f%n", biayaSewa)
                + String.format("Denda       : Rp%,.0f%n", denda)
                + String.format("TOTAL       : Rp%,.0f%n", total)
                + String.format("Metode      : %s%n", metodeBayar)
                + garis;
    }

    public String getNoStruk() {
        return noStruk;
    }

    public double getTotal() {
        return total;
    }
}
