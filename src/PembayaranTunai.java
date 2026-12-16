// Bayar pakai uang tunai.
// Gagal kalau uangnya kurang, kalau cukup hitung kembaliannya.
public class PembayaranTunai implements Pembayaran {
    private double uangDiterima;
    private double kembalian;

    public PembayaranTunai(double uangDiterima) {
        this.uangDiterima = uangDiterima;
    }

    @Override
    public boolean bayar(double jumlah) {
        if (uangDiterima < jumlah) {
            return false; // uang kurang
        }
        kembalian = uangDiterima - jumlah;
        return true;
    }

    @Override
    public String getNamaMetode() {
        return "Tunai";
    }

    public double getUangDiterima() {
        return uangDiterima;
    }

    public double getKembalian() {
        return kembalian;
    }
}
