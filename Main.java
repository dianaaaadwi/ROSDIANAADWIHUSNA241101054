class Buku {
    String judulBuku;
    String pengarang;
    int tahunTerbit;
    boolean tersedia;
    
    public Buku(String judulBuku, String pengarang, int tahunTerbit) {
        this.judulBuku = judulBuku;
        this.pengarang = pengarang;
        this.tahunTerbit = tahunTerbit;
        this.tersedia = true;
    }
    
    public void tampilkanInfo() {
        System.out.println("Judul: " + judulBuku);
        System.out.println("Pengarang: " + pengarang);
        System.out.println("Tahun: " + tahunTerbit);
        System.out.println("Status: " + (tersedia ? "Tersedia" : "Dipinjam"));
    }
}

class Anggota {
    String namaAnggota;
    String nomorAnggota;
    int jumlahPinjaman;
    
    public Anggota(String namaAnggota, String nomorAnggota) {
        this.namaAnggota = namaAnggota;
        this.nomorAnggota = nomorAnggota;
        this.jumlahPinjaman = 0;
    }
    
    public void tampilkanInfo() {
        System.out.println("Nama: " + namaAnggota);
        System.out.println("Nomor Anggota: " + nomorAnggota);
        System.out.println("Jumlah Pinjaman: " + jumlahPinjaman + " buku");
    }
}

class Perpustakaan {
    String namaPerpustakaan;
    int totalBuku;
    int bukuTersedia;
    
    public Perpustakaan(String namaPerpustakaan, int totalBuku) {
        this.namaPerpustakaan = namaPerpustakaan;
        this.totalBuku = totalBuku;
        this.bukuTersedia = totalBuku;
    }
    
    public void pinjamBuku(Anggota anggota, Buku buku) {
        System.out.println("\n=== PROSES PEMINJAMAN ===");
        
        if (buku.tersedia) {
            if (anggota.jumlahPinjaman < 3) {
                buku.tersedia = false;
                anggota.jumlahPinjaman++;
                bukuTersedia--;
                
                System.out.println(anggota.namaAnggota + " berhasil meminjam:");
                System.out.println("\"" + buku.judulBuku + "\"");
                System.out.println("Batas peminjaman: 7 hari");
            } else {
                System.out.println("Maaf, " + anggota.namaAnggota + " sudah meminjam 3 buku!");
                System.out.println("Harap kembalikan buku terlebih dahulu.");
            }
        } else {
            System.out.println("Maaf, buku \"" + buku.judulBuku + "\" sedang dipinjam.");
        }
    }
    
    public void kembalikanBuku(Anggota anggota, Buku buku, int hariTerlambat) {
        System.out.println("\n=== PROSES PENGEMBALIAN ===");
        
        buku.tersedia = true;
        anggota.jumlahPinjaman--;
        bukuTersedia++;
        
        System.out.println(anggota.namaAnggota + " mengembalikan:");
        System.out.println("\"" + buku.judulBuku + "\"");
        
        if (hariTerlambat > 0) {
            int denda = hitungDenda(hariTerlambat);
            System.out.println("Terlambat: " + hariTerlambat + " hari");
            System.out.println("Denda: Rp " + denda);
        } else {
            System.out.println("Tepat waktu! Tidak ada denda.");
        }
    }
    
    public int hitungDenda(int hari) {
        int dendaPerHari = 1000;
        return hari * dendaPerHari;
    }
    
    public void cekStatus() {
        System.out.println("\n=== STATUS PERPUSTAKAAN ===");
        System.out.println("Nama: " + namaPerpustakaan);
        System.out.println("Total Buku: " + totalBuku);
        System.out.println("Buku Tersedia: " + bukuTersedia);
        System.out.println("Buku Dipinjam: " + (totalBuku - bukuTersedia));
    }
}

public class Main {
    public static void main(String[] args) {
        Perpustakaan perpus = new Perpustakaan("Perpustakaan Kota", 10);
        
        Buku buku1 = new Buku("Laskar Pelangi", "Andrea Hirata", 2005);
        Buku buku2 = new Buku("Bumi Manusia", "Pramoedya Ananta Toer", 1980);
        Buku buku3 = new Buku("Negeri 5 Menara", "A. Fuadi", 2009);
        
        Anggota anggota1 = new Anggota("Budi Santoso", "A001");
        Anggota anggota2 = new Anggota("Siti Aminah", "A002");
        
        perpus.cekStatus();
        
        perpus.pinjamBuku(anggota1, buku1);
        perpus.pinjamBuku(anggota1, buku2);
        perpus.pinjamBuku(anggota2, buku3);
        
        System.out.println("\n=== INFO ANGGOTA ===");
        anggota1.tampilkanInfo();
        System.out.println();
        anggota2.tampilkanInfo();
        
        perpus.cekStatus();
        
        perpus.kembalikanBuku(anggota1, buku1, 0);  // Tepat waktu
        perpus.kembalikanBuku(anggota2, buku3, 3);  // Terlambat 3 hari
        
        System.out.println("\n=== INFO BUKU ===");
        buku1.tampilkanInfo();
        System.out.println();
        buku2.tampilkanInfo();
        System.out.println();
        buku3.tampilkanInfo();
        
        perpus.cekStatus();
    }
}