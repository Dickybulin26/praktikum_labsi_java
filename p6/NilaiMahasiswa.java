import java.util.Scanner;

/**
 * NilaiMahasiswa
 *
 * Program pengolahan nilai mahasiswa menggunakan array.
 * Array satu dimensi menyimpan nama, array dua dimensi
 * menyimpan nilai dua mata kuliah tiap mahasiswa.
 */
public class NilaiMahasiswa {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jumlahMahasiswa = 3;
        int jumlahMataKuliah = 2;

        String[] nama = new String[jumlahMahasiswa];
        int[][] nilai = new int[jumlahMahasiswa][jumlahMataKuliah];
        double[] rataRata = new double[jumlahMahasiswa];

        System.out.println("=== SISTEM PENGOLAHAN NILAI MAHASISWA ===");
        System.out.println();

        // Input nama dan nilai mahasiswa
        for (int i = 0; i < jumlahMahasiswa; i++) {
            System.out.print("Masukkan nama mahasiswa ke-"
                    + (i + 1) + ": ");
            nama[i] = input.nextLine();

            int total = 0;
            for (int j = 0; j < jumlahMataKuliah; j++) {
                System.out.print("Masukkan nilai Mata Kuliah "
                        + (j + 1) + ": ");
                nilai[i][j] = input.nextInt();
                total += nilai[i][j];
            }
            input.nextLine(); // membuang sisa baris (Enter)

            // Menghitung rata-rata nilai
            rataRata[i] = (double) total / jumlahMataKuliah;
            System.out.println();
        }

        // Menampilkan daftar nilai mahasiswa
        System.out.println("=== DAFTAR NILAI MAHASISWA ===");
        System.out.println();

        for (int i = 0; i < jumlahMahasiswa; i++) {
            System.out.println("Nama: " + nama[i]);
            for (int j = 0; j < jumlahMataKuliah; j++) {
                System.out.println("Nilai Mata Kuliah "
                        + (j + 1) + ": " + nilai[i][j]);
            }
            System.out.println("Rata-rata: " + rataRata[i]);
            System.out.println();
        }

        input.close();
    }
}