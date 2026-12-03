import java.util.Scanner;

public class Latihan5 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String nama, email, npm;

        System.out.print("Masukkan nama lengkap : ");
        nama = input.nextLine();

        System.out.print("Masukkan email        : ");
        email = input.nextLine();

        System.out.print("Masukkan NPM          : ");
        npm = input.nextLine();

        System.out.println("\n===== DATA MAHASISWA =====");

        System.out.println("Nama Lengkap       : " + nama);
        System.out.println("Nama Huruf Kapital : " + nama.toUpperCase());
        System.out.println("Nama Huruf Kecil   : " + nama.toLowerCase());
        System.out.println("Jumlah Karakter    : " + nama.length());
        System.out.println("Karakter Pertama   : " + nama.charAt(0));
        System.out.println("Karakter Terakhir  : "
                + nama.charAt(nama.length() - 1));

        int posisiSpasi = nama.indexOf(" ");

        if (posisiSpasi != -1) {
            System.out.println("Nama Depan         : "
                    + nama.substring(0, posisiSpasi));
        } else {
            System.out.println("Nama Depan         : " + nama);
        }

        // Mengolah data email
        System.out.println("\nEmail              : " + email);
        System.out.println("Mengandung '@'     : " + email.contains("@"));
        System.out.println("Domain Gunadarma   : "
                + email.endsWith("gunadarma.ac.id"));

        // Mengolah data NPM
        System.out.println("\nNPM                : " + npm);
        System.out.println("Jumlah Karakter NPM: " + npm.length());

        input.close();
    }
}
