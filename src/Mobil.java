// Turunan dari Kendaraan.
// Bedanya sama motor: dapat diskon 10% kalau sewa 7 hari atau lebih,
// dan dendanya full 1x tarif per hari telat.
public class Mobil extends Kendaraan {
    private int kapasitasPenumpang;

    public Mobil(String platNomor, String merk, double tarifPerHari, int kapasitasPenumpang) {
        super(platNomor, merk, tarifPerHari);
        this.kapasitasPenumpang = kapasitasPenumpang;
    }

    @Override
    public double hitungBiaya(int hari) {
        double biaya = getTarifPerHari() * hari;
        if (hari >= 7) {
            biaya *= 0.9; // diskon 10%
        }
        return biaya;
    }

    @Override
    public double hitungDenda(int hariTelat) {
        return getTarifPerHari() * hariTelat;
    }

    @Override
    public String getJenis() {
        return "Mobil";
    }

    public int getKapasitasPenumpang() {
        return kapasitasPenumpang;
    }
}
