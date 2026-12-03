import java.util.Scanner;

public class Latihan1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int nilai;
        int kategori;

        System.out.print("Masukkan nilai: ");
        nilai = input.nextInt();

        if (nilai < 0 || nilai > 100) {
            System.out.println("Nilai yang dimasukkan tidak valid.");
            return;
        }

        // Menentukan kategori berdasarkan rentang nilai
        if (nilai >= 90 && nilai <= 100) {
            kategori = 1;
        } else if (nilai >= 80 && nilai <= 89) {
            kategori = 2;
        } else if (nilai >= 70 && nilai <= 79) {
            kategori = 3;
        } else if (nilai >= 60 && nilai <= 69) {
            kategori = 4;
        } else {
            kategori = 5;
        }

        switch (kategori) {
            case 1:
                System.out.println("Kategori: A");
                if (nilai == 100) {
                    System.out.println(
                        "Luar biasa! Anda mendapatkan nilai sempurna."
                    );
                } else {
                    System.out.println(
                        "Hebat! Anda mendapatkan nilai yang sangat baik."
                    );
                }
                break;
            case 2:
                System.out.println("Kategori: B");
                System.out.println("Sangat baik! Pertahankan.");
                break;
            case 3:
                System.out.println("Kategori: C");
                System.out.println("Hampir cukup, tetap belajar lebih giat.");
                break;
            case 4:
                System.out.println("Kategori: D");
                System.out.println(
                    "Nilai mendekati cukup, tingkatkan belajar."
                );
                break;
            case 5:
                System.out.println("Kategori: E");
                System.out.println("Perlu belajar lebih giat lagi.");
                break;
            default:
                System.out.println("Kategori tidak ditemukan.");
                break;
        }

        input.close();
    }
}
