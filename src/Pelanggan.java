// Data pelanggan yang nyewa.
// ID-nya (P001, P002, ...) dibuat di RentalService, bukan di sini.
public class Pelanggan {
    private String idPelanggan;
    private String nama;
    private String noHp;

    public Pelanggan(String idPelanggan, String nama, String noHp) {
        // nama wajib diisi
        if (nama == null || nama.isBlank()) {
            throw new IllegalArgumentException("Nama pelanggan tidak boleh kosong");
        }
        this.idPelanggan = idPelanggan;
        this.nama = nama;
        this.noHp = noHp;
    }

    public String getIdPelanggan() {
        return idPelanggan;
    }

    public String getNama() {
        return nama;
    }

    public String getNoHp() {
        return noHp;
    }

    // cuma no HP yang bisa diubah
    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }
}
