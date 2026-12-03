import java.util.Scanner;

public class MenuBangunDatar {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Menampilkan menu
        System.out.println(
                "===== MENU POLA BANGUN DATAR =====");
        System.out.println("1. Segitiga Sama Sisi");
        System.out.println("2. Segitiga Siku-Siku");
        System.out.println("3. Persegi");
        System.out.println();
        System.out.print("Pilih bentuk: ");
        int pilihan = input.nextInt();

        // switch-case menentukan bentuk bangun datar
        switch (pilihan) {
            case 1:
                System.out.print(
                        "Masukkan tinggi segitiga: ");
                int tinggi = input.nextInt();
                for (int i = 1; i <= tinggi; i++) {
                    // spasi di sebelah kiri
                    for (int s = 1; s <= tinggi - i; s++) {
                        System.out.print(" ");
                    }
                    // bintang
                    for (int j = 1; j <= i; j++) {
                        System.out.print("* ");
                    }
                    System.out.println();
                }
                break;

            case 2:
                System.out.print(
                        "Masukkan tinggi segitiga: ");
                int baris = input.nextInt();
                for (int i = 1; i <= baris; i++) {
                    for (int j = 1; j <= i; j++) {
                        System.out.print("* ");
                    }
                    System.out.println();
                }
                break;

            case 3:
                System.out.print(
                        "Masukkan panjang sisi: ");
                int sisi = input.nextInt();
                for (int i = 1; i <= sisi; i++) {
                    for (int j = 1; j <= sisi; j++) {
                        System.out.print("* ");
                    }
                    System.out.println();
                }
                break;

            default:
                System.out.println("Pilihan tidak valid!");
        }
        input.close();
    }
}