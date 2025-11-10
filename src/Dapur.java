/**
 * Ini adalah kelas utama untuk menjalankan aplikasi dapur kita.
 * Kelas ini berisi metode 'main' yang akan memulai program.
 */
public class Dapur {

    /**
     * Metode 'main' sebagai entry point untuk program.
     *
     * @param args Argumen baris perintah.
     */
    public static void main(String[] args) {
        
        System.out.println("Membuka dapur...");

        //Membuat "objek" Koki dari blueprint (kelas) Koki.java
        //Kita beri nama koki baru kita "Chef Juna"
        Koki kokiUtama = new Koki("Chef Juna", "Masakan Indonesia");

        //Menyiapkan bahan-bahan untuk dimasak
        String[] bahanNasiGoreng = {"Nasi Putih", "Telur", "Kecap Manis", "Bawang Merah"};

        try {
            //Memanggil metode 'masak' dari objek kokiUtama
            String hasilMasakan = kokiUtama.masak("Nasi Goreng Spesial", bahanNasiGoreng);

            //Mencetak hasil yang dikembalikan oleh metode 'masak'
            System.out.println(hasilMasakan);

        } catch (IllegalArgumentException e) {
            //Ini akan menangkap error jika kita lupa memberi bahan
            System.out.println("Gagal memasak: " + e.getMessage());
        }

        System.out.println("Dapur telah ditutup.");
    }
}