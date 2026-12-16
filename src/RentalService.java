import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Tempat semua logika rental: nyimpen data kendaraan, pelanggan, transaksi,
// plus proses sewa, pengembalian, dan pembayaran.
// Pakai singleton supaya objeknya cuma satu dan datanya sama di semua menu.
public class RentalService {
    private static RentalService instance;

    private List<Kendaraan> daftarKendaraan;
    private List<Pelanggan> daftarPelanggan;
    private List<Transaksi> daftarTransaksi;
    private int counterPelanggan;

    // private biar ga bisa di-new dari luar, harus lewat getInstance()
    private RentalService() {
        daftarKendaraan = new ArrayList<>();
        daftarPelanggan = new ArrayList<>();
        daftarTransaksi = new ArrayList<>();
        counterPelanggan = 1;
    }

    public static RentalService getInstance() {
        if (instance == null) {
            instance = new RentalService();
        }
        return instance;
    }

    // ---------- Data master ----------

    // plat nomor ga boleh dobel
    public void tambahKendaraan(Kendaraan kendaraan) {
        for (Kendaraan k : daftarKendaraan) {
            if (k.getPlatNomor().equalsIgnoreCase(kendaraan.getPlatNomor())) {
                throw new IllegalArgumentException("Plat " + kendaraan.getPlatNomor() + " sudah terdaftar");
            }
        }
        daftarKendaraan.add(kendaraan);
    }

    public Pelanggan daftarPelanggan(String nama, String noHp) {
        String id = String.format("P%03d", counterPelanggan); // P001, P002, dst
        Pelanggan p = new Pelanggan(id, nama, noHp);
        counterPelanggan++; // dinaikin setelah berhasil, biar nomornya ga loncat
        daftarPelanggan.add(p);
        return p;
    }

    // ---------- Alur bisnis 1: Sewa ----------

    public Transaksi sewaKendaraan(String idPelanggan, String platNomor, int hari) {
        Pelanggan p = cariPelanggan(idPelanggan);
        Kendaraan k = cariKendaraan(platNomor);
        if (!k.isTersedia()) {
            throw new IllegalStateException(k.getMerk() + " sedang disewa");
        }
        Transaksi t = new Transaksi(p, k, hari);
        k.setTersedia(false);
        daftarTransaksi.add(t);
        return t;
    }

    // ---------- Alur bisnis 2: Pengembalian ----------

    public Transaksi kembalikanKendaraan(String idTransaksi, int hariPemakaian) {
        Transaksi t = cariTransaksi(idTransaksi);
        t.prosesPengembalian(hariPemakaian);
        t.getKendaraan().setTersedia(true); // bisa disewa lagi
        return t;
    }

    // ---------- Alur bisnis 3: Pembayaran ----------

    public boolean prosesPembayaran(String idTransaksi, Pembayaran metode) {
        return cariTransaksi(idTransaksi).selesaikanPembayaran(metode);
    }

    // yang dihitung cuma transaksi yang sudah lunas
    public double hitungTotalPendapatan() {
        double total = 0;
        for (Transaksi t : daftarTransaksi) {
            if (t.getStatus() == StatusTransaksi.LUNAS) {
                total += t.getTotalBayar();
            }
        }
        return total;
    }

    // ---------- Pencarian ----------
    // kalau ga ketemu langsung lempar exception, nanti ditangkap di Main

    public Kendaraan cariKendaraan(String platNomor) {
        for (Kendaraan k : daftarKendaraan) {
            if (k.getPlatNomor().equalsIgnoreCase(platNomor)) {
                return k;
            }
        }
        throw new IllegalArgumentException("Kendaraan dengan plat " + platNomor + " tidak ditemukan");
    }

    public Pelanggan cariPelanggan(String idPelanggan) {
        for (Pelanggan p : daftarPelanggan) {
            if (p.getIdPelanggan().equalsIgnoreCase(idPelanggan)) {
                return p;
            }
        }
        throw new IllegalArgumentException("Pelanggan " + idPelanggan + " tidak ditemukan");
    }

    public Transaksi cariTransaksi(String idTransaksi) {
        for (Transaksi t : daftarTransaksi) {
            if (t.getIdTransaksi().equalsIgnoreCase(idTransaksi)) {
                return t;
            }
        }
        throw new IllegalArgumentException("Transaksi " + idTransaksi + " tidak ditemukan");
    }

    // ---------- Getter ----------
    // list-nya read-only, jadi ga bisa ditambah/dihapus dari luar class ini

    public List<Kendaraan> getDaftarKendaraan() {
        return Collections.unmodifiableList(daftarKendaraan);
    }

    public List<Kendaraan> getKendaraanTersedia() {
        List<Kendaraan> hasil = new ArrayList<>();
        for (Kendaraan k : daftarKendaraan) {
            if (k.isTersedia()) {
                hasil.add(k);
            }
        }
        return hasil;
    }

    public List<Pelanggan> getDaftarPelanggan() {
        return Collections.unmodifiableList(daftarPelanggan);
    }

    public List<Transaksi> getDaftarTransaksi() {
        return Collections.unmodifiableList(daftarTransaksi);
    }
}
