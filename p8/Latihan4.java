import java.util.Scanner;

public class Latihan4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int tinggi;

        System.out.print("Masukkan tinggi segitiga: ");
        tinggi = input.nextInt();

        // segitiga dengan do-while
        int i = 1;
        do {
            int j = 1;
            do {
                System.out.print(i);
                j++;
            } while (j <= i);
            System.out.println();
            i++;
        } while (i <= tinggi);
        
    }
}