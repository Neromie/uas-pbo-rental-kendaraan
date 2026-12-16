// Enum untuk status transaksi.
// Urutannya: DISEWA -> DIKEMBALIKAN -> LUNAS
// Pakai enum biar nilainya pasti, ga kayak String yang bisa typo.
public enum StatusTransaksi {
    DISEWA,       // kendaraan masih dibawa pelanggan
    DIKEMBALIKAN, // sudah balik, tinggal bayar
    LUNAS         // sudah dibayar
}
