import java.util.Scanner;

public class IntroToOOPPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Introduction to OOP
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk memahami
         * perbedaan antara pemrograman prosedural dan object-oriented.
         */

        // ===== SEBELUM OOP: CARA PROSEDURAL =====
        System.out.println("=== SEBELUM OOP: CARA PROSEDURAL ===");

        // Latihan 1: Data mahasiswa dengan variabel terpisah (cara lama)
        // Buat variabel untuk menyimpan data 3 mahasiswa
        // Setiap mahasiswa memiliki: nama, nim, jurusan, ipk

        String namaMhs1 = "Josef Batara Hasiholan"; // Isi dengan data mahasiswa 1
        String nimMhs1 = "2481041";
        String jurusanMhs1 = "Teknik Informatika";
        double ipkMhs1 = 3.78;

        String namaMhs2 = "Saroha Marbun"; // Isi dengan data mahasiswa 2
        String nimMhs2 = "2432059";
        String jurusanMhs2 = "Akuntansi";
        double ipkMhs2 = 3.67;

        String namaMhs3 = "Eben Zai"; // Isi dengan data mahasiswa 3
        String nimMhs3 = "2481014";
        String jurusanMhs3 = "Teknik Informatika";
        double ipkMhs3 = 3.63;

        // Print semua data mahasiswa menggunakan cara prosedural
        // Implementasikan printing untuk semua mahasiswa
        System.out.println("Mahasiswa 1:");
        System.out.println("Nama    : " + namaMhs1);
        System.out.println("NIM     : " + nimMhs1);
        System.out.println("Jurusan : " + jurusanMhs1);
        System.out.println("IPK     : " + ipkMhs1);
        System.out.println();

        System.out.println("Mahasiswa 2:");
        System.out.println("Nama    : " + namaMhs2);
        System.out.println("NIM     : " + nimMhs2);
        System.out.println("Jurusan : " + jurusanMhs2);
        System.out.println("IPK     : " + ipkMhs2);
        System.out.println();

        System.out.println("Mahasiswa 3:");
        System.out.println("Nama    : " + namaMhs3);
        System.out.println("NIM     : " + nimMhs3);
        System.out.println("Jurusan : " + jurusanMhs3);
        System.out.println("IPK     : " + ipkMhs3);

        System.out.println("\\n=== MASALAH DENGAN CARA PROSEDURAL ===");
        // Tuliskan dalam komentar 3 masalah yang Anda lihat dari cara di atas
        /*
         * 1. Kita harus menulis kode print untuk setiap mahasiswa,tidak efisien jika ada banyak jumlah mahasiswa
         *
         * 2. kalau mau nambah atribut baru kayak alamat, harus namabah 3 variabel baru dan ubah semua kode print
         *
         * 3. Data dan fungsi terpisah, tidak ada cara untuk mengelompokkan data mahasiswa dengan operasi yang berhubungan
         */

        // ===== DENGAN OOP: CARA OBJECT-ORIENTED =====
        System.out.println("\\n=== DENGAN OOP: CARA OBJECT-ORIENTED ===");

        // Latihan 2: Menggunakan class Mahasiswa (akan dibuat di bawah)
        // Buat 3 object Mahasiswa
        // Set data untuk setiap mahasiswa
        Mahasiswa mhs1 = new Mahasiswa("Josef Batara Hasiholan", "2481041", "Teknik Informatika", 3.78);
        Mahasiswa mhs2 = new Mahasiswa("Saroha Marbun", "2432059", "Akuntansi", 3.67);
        Mahasiswa mhs3 = new Mahasiswa("Eben Zai", "2481014", "Teknik Informatika", 2.63);
        // Print menggunakan method dari class
        mhs1.tampilkanInfo();
        System.out.println();
        mhs2.tampilkanInfo();
        System.out.println();
        mhs3.tampilkanInfo();

        // Buat object mahasiswa dan isi datanya

        // ===== ANALOGI DUNIA NYATA =====
        System.out.println("\\n=== ANALOGI DUNIA NYATA ===");

        // Latihan 3: Implementasi analogi perpustakaan
        // Buat beberapa object Buku
        // Buat object Mahasiswa yang meminjam buku
        // Simulasikan proses peminjaman
        Buku buku1 = new Buku("Laskar Pelangi", "Andrea Hirata", "970-3062-79-7", 2005);
        Buku buku2 = new Buku("Jalan Keempat", "M Faizi", "978-602-391-814-0", 2019);
        Buku buku3 = new Buku("Kita, Kata, Cinta", "Khrisna Pabichara", "978-602-391-694-8", 2019);

        // Implementasikan analogi perpustakaan
        System.out.println("Daftar Buku di Perpustakaan:");
        buku1.tampilkanInfo();
        buku2.tampilkanInfo();
        buku3.tampilkanInfo();

        System.out.println("\n=== SIMULASI PEMINJAMAN ===");
        System.out.println(mhs1.getNama() + " meminjam buku:");
        buku1.pinjamBuku();

        System.out.println(mhs2.getNama() + " mencoba meminjam buku yang sama:");
        buku1.pinjamBuku();

        System.out.println(mhs1.getNama() + " mengembalikan buku:");
        buku1.kembalikanBuku();

        System.out.println(mhs2.getNama() + " mencoba meminjam lagi:");
        buku1.pinjamBuku();


        // ===== KEUNTUNGAN OOP =====
        System.out.println("\\n=== KEUNTUNGAN OOP ===");
        // Tuliskan dalam komentar 5 keuntungan OOP yang Anda rasakan
        /*
         * 1. Class bisa dipakai berkali-kali untuk buat banyak object tanpa nulis ulang kode yang sama
         *
         * 2. Mudah untuk di pelihara dan di update. kalau ada perubahan, tinggal ubah di satu tempat (class) dan semua object akan terpengaruh
         *
         * 3. Data dan method yang bekerja dengan data tersebut dikelompokkan dalam satu tempat (encapsulation)
         *
         * 4. gampang untuk menambah fitur baru atau membuat class baru yang mewarisi dari class yang sudah ada (inheritance)
         *
         * 5. Lebih mudah untuk memodelkan konsep dunia nyata karena object merepresentasikan entitas nyata dengan data dan perilakunya
         */
    }
}

// ===== DEFINISI CLASS =====

// Buat class Mahasiswa dengan struktur berikut:
class Mahasiswa {
    // Instance variables
    // Definisikan instance variables untuk nama, nim, jurusan, ipk
    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;

    // Constructor
    // Buat constructor untuk inisialisasi data mahasiswa
    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    // Methods
    // Buat method untuk menampilkan informasi mahasiswa
    public void tampilkanInfo() {
        System.out.println("Nama    : " + nama);
        System.out.println("NIM     : " + nim);
        System.out.println("Jurusan : " + jurusan);
        System.out.println("IPK     : " + ipk);
        System.out.println("Status  : " + (isLulus() ? "LULUS" : "TIDAK LULUS"));
        System.out.println("Predikat: " + hitungPredikat());
    }
    // Buat method untuk mengecek apakah mahasiswa lulus (IPK >= 2.75)
    public boolean isLulus() {
        return ipk >= 2.75;
    }
    // Buat method untuk menghitung predikat berdasarkan IPK
    public String hitungPredikat() {
        if (ipk >= 3.75) {
            return "Cumlaude";
        } else if (ipk >= 3.50) {
            return "Sangat Memuaskan";
        } else if (ipk >= 3.00) {
            return "Memuaskan";
        } else if (ipk >= 2.75) {
            return "Cukup";
        } else {
            return "Tidak Lulus";
        }
    }

    public String getNama() {
        return nama;
    }

}

// Buat class Buku dengan struktur berikut:
class Buku {
    // Instance variables
        // Definisikan variables untuk judul, penulis, isbn, tahunTerbit, tersedia
    private String judul;
    private String penulis;
    private String isbn;
    private int tahunTerbit;
    private boolean tersedia;

    // Constructor
    // Buat constructor
    public Buku(String judul, String penulis, String isbn, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.isbn = isbn;
        this.tahunTerbit = tahunTerbit;
        this.tersedia = true;
    }

    // Methods
    // Buat method untuk menampilkan info buku
    public void tampilkanInfo() {
        System.out.println("Judul       : " + judul);
        System.out.println("Penulis     : " + penulis);
        System.out.println("ISBN        : " + isbn);
        System.out.println("Tahun Terbit: " + tahunTerbit);
        System.out.println("Status      : " + (tersedia ? "Tersedia" : "Dipinjam"));
        System.out.println("--------------------------");
    }
    // Buat method untuk meminjam buku
    public void pinjamBuku() {
        if (tersedia) {
            tersedia = false;
            System.out.println("Buku '" + judul + "' berhasil dipinjam.");
        } else {
            System.out.println("Maaf, buku '" + judul + "' sedang dipinjam.");
        }
    }
    // Buat method untuk mengembalikan buku
    public void kembalikanBuku() {
        if (!tersedia) {
            tersedia = true;
            System.out.println("Buku '" + judul + "' berhasil dikembalikan.");
        } else {
            System.out.println("Buku '" + judul + "' sudah ada di perpustakaan.");
        }
    }

    public String getJudul() {
        return judul;
    }

}

// Buat class Perpustakaan yang mengelola buku dan peminjaman
class Perpustakaan {
    // Implementasikan class perpustakaan
    private String namaPerpustakaan;
    private Buku[] daftarBuku;
    private int jumlahBuku;

    public Perpustakaan(String namaPerpustakaan, int kapasitas) {
        this.namaPerpustakaan = namaPerpustakaan;
        this.daftarBuku = new Buku[kapasitas];
        this.jumlahBuku = 0;
    }

    public void tambahBuku(Buku buku) {
        if (jumlahBuku < daftarBuku.length) {
            daftarBuku[jumlahBuku] = buku;
            jumlahBuku++;
            System.out.println("Buku '" + buku.getJudul() + "' berhasil ditambahkan.");
        } else {
            System.out.println("Perpustakaan sudah penuh!");
        }
    }

    public void tampilkanSemuaBuku() {
        System.out.println("\n=== Daftar Buku di " + namaPerpustakaan + " ===");
        for (int i = 0; i < jumlahBuku; i++) {
            System.out.println((i + 1) + ".");
            daftarBuku[i].tampilkanInfo();
        }
    }

    public Buku cariBuku(String judul) {
        for (int i = 0; i < jumlahBuku; i++) {
            if (daftarBuku[i].getJudul().equalsIgnoreCase(judul)) {
                return daftarBuku[i];
            }
        }
        return null;
    }
}
