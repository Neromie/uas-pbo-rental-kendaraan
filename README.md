# Aplikasi Rental Kendaraan

Project UAS **Praktikum Pemrograman Berbasis Obyek (PBO)**. Aplikasi ini berbasis console dan dibuat dengan Java.

| | |
|---|---|
| Nama | Hilmi Syahputra Wahyudi |
| NRP | 3125600029 |
| Kelas | D4 Teknik Informatika A |
| Kampus | Politeknik Elektronika Negeri Surabaya (PENS) |

## Deskripsi

Aplikasi ini membantu usaha penyewaan motor dan mobil. Fiturnya:

- mencatat data kendaraan dan pelanggan
- membuat transaksi sewa
- memproses pengembalian kendaraan beserta denda keterlambatan
- menerima pembayaran tunai atau transfer, lalu mencetak struk

Semua data disimpan di memori menggunakan `ArrayList` selama program berjalan.

## Cara Menjalankan

Butuh **JDK 17** atau lebih baru.

```bash
cd src
javac *.java
java Main
```

## Menu

| Menu | Fitur |
|---|---|
| 1 | Lihat daftar kendaraan |
| 2 | Daftar pelanggan baru |
| 3 | Sewa kendaraan |
| 4 | Pengembalian kendaraan |
| 5 | Pembayaran (tunai / transfer) |
| 6 | Riwayat transaksi & total pendapatan |
| 7 | Simulasi biaya sewa |
| 0 | Keluar |

### Alur bisnis utama

1. **Sewa**: transaksi dibuat dengan status `DISEWA`, lalu kendaraan ditandai sedang disewa.
2. **Pengembalian**: sistem menghitung hari telat dan denda, lalu status berubah menjadi `DIKEMBALIKAN`.
3. **Pembayaran**: setelah pembayaran diterima, struk dicetak dan status berubah menjadi `LUNAS`.

### Aturan bisnis

| Jenis | Biaya sewa | Denda keterlambatan |
|---|---|---|
| Motor | tarif × hari | 50% tarif × hari telat |
| Mobil | tarif × hari, diskon 10% jika sewa ≥ 7 hari | 100% tarif × hari telat |

## UML Class Diagram

![Class Diagram](uml/class-diagram-demo.png)

Versi lengkap yang memuat semua atribut dan method ada di [`uml/class-diagram.png`](uml/class-diagram.png). Versi SVG-nya ada di [`uml/class-diagram.svg`](uml/class-diagram.svg).

## Struktur Kelas

| Kelas | Jenis | Tanggung jawab |
|---|---|---|
| `Main` | class | Menu console, input/output |
| `RentalService` | class (Singleton) | Logika bisnis dan penyimpanan data |
| `Kendaraan` | abstract class | Data umum kendaraan, kontrak hitung biaya & denda |
| `Motor`, `Mobil` | class | Rumus biaya dan denda masing-masing |
| `Pelanggan` | class | Data penyewa |
| `Transaksi` | class | Satu kali sewa → kembali → bayar |
| `StatusTransaksi` | enum | `DISEWA`, `DIKEMBALIKAN`, `LUNAS` |
| `Struk` | class | Bukti pembayaran |
| `Pembayaran` | interface | Kontrak metode pembayaran |
| `PembayaranTunai`, `PembayaranTransfer` | class | Implementasi pembayaran |
| `Cetakable` | interface | Kontrak obyek yang bisa ditampilkan |

## Penerapan Konsep OOP

| Konsep | Penerapan |
|---|---|
| Encapsulation | Semua atribut `private`, akses lewat getter/setter, tarif divalidasi, list dikembalikan read-only |
| Inheritance | `Motor` dan `Mobil` extends `Kendaraan` |
| Abstract class | `Kendaraan` dengan `hitungBiaya()`, `hitungDenda()`, `getJenis()` |
| Interface | `Cetakable` dan `Pembayaran` |
| Polymorphism | `kendaraan.hitungBiaya()` di `Transaksi`, `metode.bayar()`, menu 1 dan menu 7 |
| Association | `Transaksi` → `Pelanggan`, `Kendaraan` |
| Aggregation | `RentalService` mengelola list `Kendaraan`, `Pelanggan`, `Transaksi` |
| Composition | `Transaksi` memiliki `Struk` (struk hanya dibuat di dalam transaksi) |
| Dependency | `Transaksi` dan `RentalService` memakai `Pembayaran` sebagai parameter |
| Collection | `ArrayList` di `RentalService` |
| Design pattern | Singleton (`RentalService`), Strategy (`Pembayaran`) |

## Struktur Folder

```
├── src/    kode program Java (13 file)
└── uml/    UML class diagram (PNG, SVG, PlantUML)
```
