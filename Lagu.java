
/**
 * KELOMPOK 3
 * 1. Stephanie Rosalind Hulu (2902773375)
 * 2. Muhammad Aryazid (2902789846)
 * 3. Faisal Abdul Rahman (2902789783)
 * 4. Rahmad Rizki (2902791402)
 * 5. Rafi Bagus Prayoga (2902792323)
 */

public class Lagu {

    private String judul;
    private String artis;
    private double durasi;

    // Constructor
    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    // Getter
    public String getJudul() {
        return judul;
    }

    public String getArtis() {
        return artis;
    }

    public double getDurasi() {
        return durasi;
    }

    // Setter
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setArtis(String artis) {
        this.artis = artis;
    }

    public void setDurasi(double durasi) {
        this.durasi = durasi;
    }

    // Menampilkan informasi lagu
    public void tampilkanInfo() {
        System.out.println("Judul  : " + judul);
        System.out.println("Artis  : " + artis);
        System.out.printf("Durasi : %.2f menit%n", durasi);
        System.out.println();
    }
}
