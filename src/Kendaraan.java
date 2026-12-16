// Class induk untuk semua kendaraan (Motor dan Mobil).
// Dibuat abstract karena ga ada kendaraan yang "cuma kendaraan",
// pasti motor atau mobil. Jadi ga bisa di-new langsung.
public abstract class Kendaraan implements Cetakable {
    // atribut dibuat private, aksesnya lewat getter/setter
    private String platNomor;
    private String merk;
    private double tarifPerHari;
    private boolean tersedia;

    public Kendaraan(String platNomor, String merk, double tarifPerHari) {
        this.platNomor = platNomor;
        this.merk = merk;
        this.tarifPerHari = validasiTarif(tarifPerHari);
        this.tersedia = true; // kendaraan baru otomatis tersedia
    }

    // cek tarif ga boleh 0 atau minus, dipakai di constructor dan setter
    private static double validasiTarif(double tarif) {
        if (tarif <= 0) {
            throw new IllegalArgumentException("Tarif harus lebih dari 0");
        }
        return tarif;
    }

    // method abstract, isinya beda-beda tiap subclass
    public abstract double hitungBiaya(int hari);

    public abstract double hitungDenda(int hariTelat);

    public abstract String getJenis();

    // dari interface Cetakable, nampilin data kendaraan dalam satu baris
    @Override
    public String cetak() {
        return String.format("%-6s | %-10s | %-18s | Rp%,10.0f/hari | %s",
                getJenis(), platNomor, merk, tarifPerHari, tersedia ? "Tersedia" : "Disewa");
    }

    // plat dan merk ga ada setter karena ga boleh diganti
    public String getPlatNomor() {
        return platNomor;
    }

    public String getMerk() {
        return merk;
    }

    public double getTarifPerHari() {
        return tarifPerHari;
    }

    public void setTarifPerHari(double tarifPerHari) {
        this.tarifPerHari = validasiTarif(tarifPerHari);
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }
}
