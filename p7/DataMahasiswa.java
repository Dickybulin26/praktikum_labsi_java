import java.util.Scanner;

/**
 * DataMahasiswa
 *
 * Program pengolahan data identitas mahasiswa menggunakan
 * method-method pada class String.
 */
public class DataMahasiswa {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== PENGOLAHAN DATA IDENTITAS MAHASISWA ===");
        System.out.println();

        // Input data mahasiswa
        System.out.print("Masukkan nama lengkap : ");
        String nama = input.nextLine();
        System.out.print("Masukkan username     : ");
        String username = input.nextLine();
        System.out.print("Masukkan email        : ");
        String email = input.nextLine();

        // trim(): menghilangkan spasi di awal dan akhir input
        nama = nama.trim();
        username = username.trim();
        email = email.trim();

        // length(): menghitung jumlah karakter nama
        int panjangNama = nama.length();

        // toUpperCase(): nama menjadi huruf kapital
        String namaKapital = nama.toUpperCase();

        // toLowerCase(): username menjadi huruf kecil
        String usernameKecil = username.toLowerCase();

        // charAt(): karakter pertama dari nama
        char hurufPertama = nama.charAt(0);

        // substring(): mengambil nama depan
        int posisiSpasi = nama.indexOf(" ");
        String namaDepan;
        if (posisiSpasi != -1) {
            namaDepan = nama.substring(0, posisiSpasi);
        } else {
            namaDepan = nama;
        }

        // replace(): spasi pada nama diganti underscore
        String namaUnderscore = nama.replace(" ", "_");

        // contains(): memeriksa karakter @ pada email
        boolean adaAt = email.contains("@");

        // indexOf(): posisi karakter @ pada email
        int posisiAt = email.indexOf("@");

        // Menampilkan hasil pengolahan data
        System.out.println();
        System.out.println("=== HASIL PENGOLAHAN DATA ===");
        System.out.println();
        System.out.println("Nama setelah trim()     : " + nama);
        System.out.println("Jumlah karakter nama    : " + panjangNama);
        System.out.println("Nama huruf kapital      : " + namaKapital);
        System.out.println("Username huruf kecil    : " + usernameKecil);
        System.out.println("Karakter pertama nama   : " + hurufPertama);
        System.out.println("Nama depan              : " + namaDepan);
        System.out.println("Nama dengan underscore  : " + namaUnderscore);
        System.out.println("Email mengandung '@'    : " + adaAt);
        System.out.println("Posisi '@' pada email   : " + posisiAt);

        input.close();
    }
}