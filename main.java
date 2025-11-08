// Class Sepeda
class Sepeda {
    String kodeSepeda;
    String jenisSepeda;
    int hargaPerJam;
    boolean sedangDisewa;
    
    // Constructor
    Sepeda(String kodeSepeda, String jenisSepeda, int hargaPerJam) {
        this.kodeSepeda = kodeSepeda;
        this.jenisSepeda = jenisSepeda;
        this.hargaPerJam = hargaPerJam;
        this.sedangDisewa = false;
    }
    
    // Method untuk tampilkan info sepeda
    void tampilkanInfo() {
        System.out.println("Kode: " + kodeSepeda);
        System.out.println("Jenis: " + jenisSepeda);
        System.out.println("Harga: Rp " + hargaPerJam + "/jam");
        System.out.println("Status: " + (sedangDisewa ? "Sedang Disewa" : "Tersedia"));
    }
    
    // Method untuk cek ketersediaan
    boolean tersedia() {
        return !sedangDisewa;
    }
}

// Class Penyewa
class Penyewa {
    String nama;
    String noKTP;
    
    // Constructor
    Penyewa(String nama, String noKTP) {
        this.nama = nama;
        this.noKTP = noKTP;
    }
    
    // Method untuk sewa sepeda
    void sewaSepeda(Sepeda sepeda, int durasi) {
        System.out.println("\n=== TRANSAKSI SEWA ===");
        System.out.println("Penyewa: " + nama);
        System.out.println("No KTP: " + noKTP);
        System.out.println("Sepeda: " + sepeda.jenisSepeda + " (" + sepeda.kodeSepeda + ")");
        System.out.println("Durasi: " + durasi + " jam");
        
        if (sepeda.tersedia()) {
            int totalBiaya = sepeda.hargaPerJam * durasi;
            System.out.println("Total Biaya: Rp " + totalBiaya);
            sepeda.sedangDisewa = true;
            System.out.println("Status: BERHASIL DISEWA");
        } else {
            System.out.println("Status: GAGAL");
            System.out.println("Sepeda sedang disewa orang lain!");
        }
    }
    
    // Method untuk kembalikan sepeda
    void kembalikanSepeda(Sepeda sepeda) {
        System.out.println("\n=== PENGEMBALIAN SEPEDA ===");
        System.out.println("Penyewa: " + nama);
        System.out.println("Sepeda: " + sepeda.jenisSepeda + " (" + sepeda.kodeSepeda + ")");
        
        if (!sepeda.tersedia()) {
            sepeda.sedangDisewa = false;
            System.out.println("Status: BERHASIL DIKEMBALIKAN");
            System.out.println("Terima kasih sudah menggunakan layanan kami!");
        } else {
            System.out.println("Status: GAGAL");
            System.out.println("Sepeda ini tidak sedang disewa!");
        }
    }
}

// Class TokoRental
class TokoRental {
    String namaToko;
    int totalPendapatan;
    
    // Constructor
    TokoRental(String namaToko) {
        this.namaToko = namaToko;
        this.totalPendapatan = 0;
    }
    
    // Method untuk tampilkan header
    void tampilkanHeader() {
        System.out.println("=====================================");
        System.out.println("  " + namaToko.toUpperCase());
        System.out.println("  Rental Sepeda Murah & Terpercaya");
        System.out.println("=====================================");
    }
    
    // Method untuk catat pendapatan
    void catatPendapatan(int jumlah) {
        totalPendapatan = totalPendapatan + jumlah;
    }
    
    // Method untuk tampilkan laporan
    void tampilkanLaporan() {
        System.out.println("\n=== LAPORAN PENDAPATAN ===");
        System.out.println("Toko: " + namaToko);
        System.out.println("Total Pendapatan: Rp " + totalPendapatan);
    }
}

// Class Main
class RentalSepeda {
    public static void main(String[] args) {
        // Buat object toko rental
        TokoRental toko = new TokoRental("Rental Sepeda Surabaya");
        toko.tampilkanHeader();
        
        // Buat object sepeda
        Sepeda sepeda1 = new Sepeda("SP001", "Sepeda Gunung", 15000);
        Sepeda sepeda2 = new Sepeda("SP002", "Sepeda Balap", 20000);
        Sepeda sepeda3 = new Sepeda("SP003", "Sepeda Lipat", 12000);
        
        // Tampilkan katalog sepeda
        System.out.println("\n=== KATALOG SEPEDA ===");
        System.out.println("\n1.");
        sepeda1.tampilkanInfo();
        System.out.println("\n2.");
        sepeda2.tampilkanInfo();
        System.out.println("\n3.");
        sepeda3.tampilkanInfo();
        
        // Buat object penyewa
        Penyewa penyewa1 = new Penyewa("Andi Wijaya", "3578123456789012");
        Penyewa penyewa2 = new Penyewa("Siti Aminah", "3578987654321098");
        
        // Transaksi sewa
        penyewa1.sewaSepeda(sepeda1, 3);
        toko.catatPendapatan(sepeda1.hargaPerJam * 3);
        
        penyewa2.sewaSepeda(sepeda2, 2);
        toko.catatPendapatan(sepeda2.hargaPerJam * 2);
        
        // Coba sewa sepeda yang sedang disewa
        penyewa2.sewaSepeda(sepeda1, 1);
        
        // Tampilkan status sepeda
        System.out.println("\n=== STATUS SEPEDA SAAT INI ===");
        System.out.println("\n1.");
        sepeda1.tampilkanInfo();
        System.out.println("\n2.");
        sepeda2.tampilkanInfo();
        System.out.println("\n3.");
        sepeda3.tampilkanInfo();
        
        // Pengembalian sepeda
        penyewa1.kembalikanSepeda(sepeda1);
        
        // Tampilkan status setelah pengembalian
        System.out.println("\n=== STATUS SEPEDA SETELAH PENGEMBALIAN ===");
        System.out.println("\n1.");
        sepeda1.tampilkanInfo();
        
        // Laporan pendapatan
        toko.tampilkanLaporan();
        
        System.out.println("\n=====================================");
        System.out.println("  TERIMA KASIH - HATI-HATI DI JALAN");
        System.out.println("=====================================");
    }
}