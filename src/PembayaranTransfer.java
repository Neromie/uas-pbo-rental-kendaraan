// Bayar lewat transfer bank (simulasi).
// Dianggap berhasil kalau nama bank dan no rekening diisi.
public class PembayaranTransfer implements Pembayaran {
    private String namaBank;
    private String noRekening;

    public PembayaranTransfer(String namaBank, String noRekening) {
        this.namaBank = namaBank;
        this.noRekening = noRekening;
    }

    @Override
    public boolean bayar(double jumlah) {
        return namaBank != null && !namaBank.isBlank()
                && noRekening != null && !noRekening.isBlank();
    }

    @Override
    public String getNamaMetode() {
        return "Transfer " + namaBank;
    }

    public String getNamaBank() {
        return namaBank;
    }

    public String getNoRekening() {
        return noRekening;
    }
}
