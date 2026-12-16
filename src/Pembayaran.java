// Interface untuk metode pembayaran (tunai / transfer).
// Transaksi cukup manggil bayar() tanpa perlu tau cara bayarnya gimana.
// Kalau nanti mau nambah metode lain (misal QRIS), tinggal bikin class baru yang implements ini.
public interface Pembayaran {
    // return true kalau pembayaran berhasil
    boolean bayar(double jumlah);

    // nama metode, buat ditampilkan di struk
    String getNamaMetode();
}
