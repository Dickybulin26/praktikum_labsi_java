import java.util.Scanner;

public class Latihan3 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int tinggi;

        System.out.print("Masukkan tinggi segitiga: ");
        tinggi = input.nextInt();

        int i = 1;

        while (i <= tinggi) {
            int j = 1;

            // Cetak spasi sebanyak (tinggi - i)
            while (j <= tinggi - i) {
                System.out.print(" ");
                j++;
            }

            int k = 1;

            // Cetak bintang sebanyak (2 * i - 1)
            while (k <= (2 * i - 1)) {
                System.out.print("*");
                k++;
            }

            System.out.println();
            i++;
        }

        input.close();
    }
}
