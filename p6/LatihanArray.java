import java.util.Scanner;

public class LatihanArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Deklarasi dan pembuatan array
        int[] nilai = new int[5];

        // Input nilai ke dalam array
        for (int i = 0; i < nilai.length; i++) {
            System.out.print("Masukkan nilai angka mahasiswa ke-" + (i + 1) + ": ");
            nilai[i] = scanner.nextInt();
        }

        // Output nilai dari array
        System.out.println("\nDaftar Nilai Mahasiswa: ");
        
        for (int i = 0; i < nilai.length; i++) {
            System.out.println("nilai ke-" + (i + 1) + ": " + nilai[i]);
        }
        scanner.close();
    }
}
