import java.util.Scanner;

public class Latihan2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int tinggi;

        System.out.print("Masukkan tinggi segitiga: ");
        tinggi = input.nextInt();

        for (int i = 1; i <= tinggi; i++) {
            // Cetak spasi sebanyak (tinggi - i) agar segitiga rata kanan
            for (int j = 1; j <= tinggi - i; j++) {
                System.out.print(" ");
            }

            // Cetak bintang sebanyak i
            for (int k = 1; k <= i; k++) {
                System.out.print("*");
            }

            System.out.println();
        }

        input.close();
    }
}
