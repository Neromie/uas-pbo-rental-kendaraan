// Interface buat objek yang bisa ditampilkan ke layar.
// Dipakai sama Kendaraan dan Struk, jadi keduanya wajib punya method cetak().
public interface Cetakable {
    // balikin String, nanti yang manggil tinggal println
    String cetak();
}
