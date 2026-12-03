import java.util.Scanner;

public class DataBuku {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input data buku
        System.out.print("Masukkan judul buku  : ");
        String judul = input.nextLine();
        System.out.print("Masukkan nama penulis: ");
        String penulis = input.nextLine();
        System.out.print("Masukkan kode buku   : ");
        String kode = input.nextLine();

        // toUpperCase() dan toLowerCase()
        String judulKapital = judul.toUpperCase();
        String penulisKecil = penulis.toLowerCase();

        // length(): jumlah karakter judul
        int jumlah = judul.length();

        // charAt(): karakter pertama dan terakhir
        char pertama = judul.charAt(0);
        char terakhir = judul.charAt(jumlah - 1);

        // indexOf() dan substring(): kata pertama
        int spasi = judul.indexOf(" ");
        String kataPertama = judul;
        if (spasi != -1) {
            kataPertama = judul.substring(0, spasi);
        }

        // contains(): memeriksa kata 'Java'
        boolean adaJava = judul.contains("Java");

        // replace(): mengganti kata 'Java'
        String judulBaru = judul.replace("Java", "Python");

        // Menampilkan hasil
        System.out.println();
        System.out.println("===== DATA BUKU =====");
        System.out.println("Judul Buku          : "
                + judul);
        System.out.println("Judul Huruf Kapital : "
                + judulKapital);
        System.out.println("Nama Penulis        : "
                + penulisKecil);
        System.out.println("Jumlah Karakter     : "
                + jumlah);
        System.out.println("Karakter Pertama    : "
                + pertama);
        System.out.println("Karakter Terakhir   : "
                + terakhir);
        System.out.println("Kata Pertama        : "
                + kataPertama);
        System.out.println("Mengandung 'Java'   : "
                + adaJava);
        System.out.println("Judul Baru          : "
                + judulBaru);
        System.out.println("Kode Buku           : "
                + kode);
        System.out.println("Jumlah Karakter Kode: "
                + kode.length());

        input.close();
    }
}