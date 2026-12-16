// Turunan dari Kendaraan.
// Biaya = tarif x hari, denda telat = setengah tarif per hari.
public class Motor extends Kendaraan {
    private int cc;

    public Motor(String platNomor, String merk, double tarifPerHari, int cc) {
        super(platNomor, merk, tarifPerHari); // panggil constructor Kendaraan
        this.cc = cc;
    }

    @Override
    public double hitungBiaya(int hari) {
        return getTarifPerHari() * hari;
    }

    @Override
    public double hitungDenda(int hariTelat) {
        return 0.5 * getTarifPerHari() * hariTelat;
    }

    @Override
    public String getJenis() {
        return "Motor";
    }

    public int getCc() {
        return cc;
    }
}
