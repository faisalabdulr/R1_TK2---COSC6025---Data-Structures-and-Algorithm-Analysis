/**
 * KELOMPOK 3
 * 1. Stephanie Rosalind Hulu (2902773375)
 * 2. Muhammad Aryazid (2902789846)
 * 3. Faisal Abdul Rahman (2902789783)
 * 4. Rahmad Rizki (2902791402)
 * 5. Rafi Bagus Prayoga (2902792323)
 */

import java.util.Scanner;

public class PlaylistArray {

    // Array statis dengan kapasitas maksimal 10 lagu
    static Lagu[] playlist = new Lagu[10];
    static int jumlahLagu = 0;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int pilihan;

        do {

            System.out.println("\n========== MENU PLAYLIST MUSIK ==========");
            System.out.println("1. Tampilkan semua lagu");
            System.out.println("2. Tambah lagu baru");
            System.out.println("3. Hapus lagu berdasarkan judul");
            System.out.println("4. Cari lagu berdasarkan judul");
            System.out.println("5. Urutkan lagu berdasarkan durasi");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu : ");

            pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {

                case 1:
                    tampilkanSemuaLagu();
                    break;

                case 2:

                    if (jumlahLagu == playlist.length) {
                        System.out.println("Playlist sudah penuh.");
                        break;
                    }

                    System.out.print("Masukkan Judul Lagu : ");
                    String judul = scanner.nextLine();

                    System.out.print("Masukkan Nama Artis : ");
                    String artis = scanner.nextLine();

                    System.out.print("Masukkan Durasi (menit) : ");
                    double durasi = scanner.nextDouble();
                    scanner.nextLine();

                    if (durasi <= 0) {
                        System.out.println("Durasi harus lebih dari 0.");
                        break;
                    }

                    Lagu laguBaru = new Lagu(judul, artis, durasi);
                    tambahLagu(laguBaru);

                    break;

                case 3:

                    System.out.print("Masukkan judul lagu yang akan dihapus : ");
                    String judulHapus = scanner.nextLine();

                    hapusLagu(judulHapus);

                    break;

                case 4:

                    System.out.print("Masukkan judul lagu yang dicari : ");
                    String judulCari = scanner.nextLine();

                    cariLagu(judulCari);

                    break;

                case 5:

                    if (jumlahLagu == 0) {
                        System.out.println("Playlist kosong. Tidak ada lagu yang dapat diurutkan.");
                        break;
                    }

                    System.out.println("\n===== SEBELUM SORTING =====");
                    tampilkanSemuaLagu();

                    urutkanLaguBerdasarkanDurasi();

                    System.out.println("\n===== SETELAH SORTING =====");
                    tampilkanSemuaLagu();

                    break;

                case 6:

                    System.out.println("Terima kasih telah menggunakan program.");
                    break;

                default:

                    System.out.println("Pilihan tidak valid.");

            }

        } while (pilihan != 6);

        scanner.close();

    }

    // ==================================================
    // Traversal
    // Menampilkan seluruh lagu pada playlist
    // Time Complexity : O(n)
    // ==================================================
    public static void tampilkanSemuaLagu() {

        if (jumlahLagu == 0) {
            System.out.println("Playlist kosong.");
            return;
        }

        System.out.println("\n========== DAFTAR LAGU ==========");

        for (int i = 0; i < jumlahLagu; i++) {

            System.out.println("Lagu ke-" + (i + 1));
            playlist[i].tampilkanInfo();

        }

    }

    // ==================================================
    // Insertion
    // Menambahkan lagu baru ke playlist
    // Time Complexity : O(1)
    // ==================================================
    public static void tambahLagu(Lagu laguBaru) {

        if (jumlahLagu == playlist.length) {
            System.out.println("Playlist sudah penuh.");
            return;
        }

        playlist[jumlahLagu] = laguBaru;
        jumlahLagu++;

        System.out.println("Lagu berhasil ditambahkan.");
        System.out.println("Jumlah lagu saat ini : " + jumlahLagu);

    }

    // ==================================================
    // Deletion
    // Menghapus lagu berdasarkan judul
    // Time Complexity : O(n)
    // ==================================================
    public static void hapusLagu(String judul) {

        if (jumlahLagu == 0) {
            System.out.println("Playlist kosong.");
            return;
        }

        int index = -1;

        // Linear Search untuk mencari lagu yang akan dihapus
        for (int i = 0; i < jumlahLagu; i++) {

            if (playlist[i].getJudul().equalsIgnoreCase(judul)) {
                index = i;
                break;
            }

        }

        if (index == -1) {
            System.out.println("Lagu tidak ditemukan.");
            return;
        }

        // Menggeser elemen array ke kiri
        for (int i = index; i < jumlahLagu - 1; i++) {
            playlist[i] = playlist[i + 1];
        }

        playlist[jumlahLagu - 1] = null;
        jumlahLagu--;

        System.out.println("Lagu \"" + judul + "\" berhasil dihapus.");
        System.out.println("Jumlah lagu saat ini : " + jumlahLagu);

    }

    // ==================================================
    // Searching (Linear Search)
    // Mencari lagu berdasarkan judul
    // Time Complexity : O(n)
    // ==================================================
    public static void cariLagu(String judul) {

        if (jumlahLagu == 0) {
            System.out.println("Playlist kosong.");
            return;
        }

        boolean ditemukan = false;

        for (int i = 0; i < jumlahLagu; i++) {

            if (playlist[i].getJudul().equalsIgnoreCase(judul)) {

                System.out.println("\n===== LAGU DITEMUKAN =====");
                playlist[i].tampilkanInfo();

                ditemukan = true;
                break;

            }

        }

        if (!ditemukan) {
            System.out.println("Lagu tidak ditemukan.");
        }

    }

    // ==================================================
    // Sorting (Bubble Sort)
    // Mengurutkan lagu berdasarkan durasi (Ascending)
    // Time Complexity : O(n²)
    // ==================================================
    public static void urutkanLaguBerdasarkanDurasi() {

        for (int i = 0; i < jumlahLagu - 1; i++) {

            for (int j = 0; j < jumlahLagu - i - 1; j++) {

                if (playlist[j].getDurasi() > playlist[j + 1].getDurasi()) {

                    Lagu temp = playlist[j];
                    playlist[j] = playlist[j + 1];
                    playlist[j + 1] = temp;

                }

            }

        }

    }

}