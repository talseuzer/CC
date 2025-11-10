import java.util.Arrays;

/**
 * Mewakili seorang Koki profesional di dapur.
 *
 * Kelas ini menyimpan informasi tentang koki dan aksi yang bisa mereka
 * lakukan, seperti menyiapkan bahan dan memasak hidangan.
 *
 * @author  Titan El Haqi
 * @version 1.0
 * @since   2025-11-10
 */
public class Koki {

    /**
     * Nama lengkap dari koki.
     */
    private String nama;

    /**
     * Keahlian utama koki (misalnya: "Masakan Padang", "Pastry").
     */
    private String spesialisasi;

    /**
     * Membuat objek Koki baru.
     * Ini adalah "constructor" untuk kelas Koki.
     *
     * @param nama Nama lengkap untuk koki.
     * @param spesialisasi Keahlian utama koki.
     */
    public Koki(String nama, String spesialisasi) {
        this.nama = nama;
        this.spesialisasi = spesialisasi;
    }

    /**
     * Mensimulasikan proses persiapan bahan-bahan.
     * <p>
     * Ini adalah metode 'void' (tidak mengembalikan nilai),
     * sehingga tidak memiliki tag @return.
     * </p>
     */
    public void siapkanBahan() {
        System.out.println(this.nama + " sedang mencuci dan memotong bahan...");
        // Logika untuk menyiapkan bahan
    }

    /**
     * Memasak hidangan berdasarkan nama dan daftar bahan.
     *
     * Metode ini akan memeriksa apakah ada bahan sebelum memasak.
     *
     * @param namaMasakan Nama hidangan yang akan dimasak (misalnya: "Nasi Goreng").
     * @param bahan       Sebuah array String yang berisi daftar bahan-bahan.
     * @return            Sebuah pesan String yang menandakan masakan telah selesai.
     * @throws IllegalArgumentException jika array 'bahan' null atau kosong.
     */
    public String masak(String namaMasakan, String[] bahan) {

        //Validasi input
        if (bahan == null || bahan.length == 0) {
            throw new IllegalArgumentException("Tidak bisa memasak, bahan tidak boleh kosong!");
        }

        //Panggil metode lain
        this.siapkanBahan();

        //Logika inti metode
        System.out.println(this.nama + " mulai memasak " + namaMasakan + "...");
        System.out.println("Menggunakan bahan: " + Arrays.toString(bahan));
        
        //Mensimulasikan waktu memasak
        try {
            Thread.sleep(1000); // Tunggu 1 detik
        } catch (InterruptedException e) {
            System.out.println("Proses memasak terganggu!");
        }

        String pesanSelesai = namaMasakan + " spesial " + this.spesialisasi + " telah matang!";
        
        //Kembalikan nilai sesuai tag @return
        return pesanSelesai;
    }

    /**
     * Mendapatkan nama koki.
     * Ini adalah metode "getter" sederhana.
     *
     * @return Nama lengkap koki.
     */
    public String getNama() {
        return this.nama;
    }
}