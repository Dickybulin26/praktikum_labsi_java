import java.util.Scanner;

/**
 * DataMahasiswa
 *
 * Program sederhana untuk menginput data mahasiswa (nama, NPM,
 * nilai tugas, nilai UTS, dan nilai UAS), kemudian menghitung
 * nilai akhir dan menampilkannya.
 *
 * Bobot nilai akhir: Tugas 20%, UTS 30%, UAS 50%.
 */
public class DataMahasiswa {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input data mahasiswa
        System.out.println("===== INPUT DATA MAHASISWA =====");
        System.out.print("Masukkan Nama        : ");
        String nama = input.nextLine();
        System.out.print("Masukkan NPM         : ");
        String npm = input.nextLine();
        System.out.print("Masukkan Nilai Tugas : ");
        double nilaiTugas = input.nextDouble();
        System.out.print("Masukkan Nilai UTS   : ");
        double nilaiUTS = input.nextDouble();
        System.out.print("Masukkan Nilai UAS   : ");
        double nilaiUAS = input.nextDouble();

        // Menghitung nilai akhir
        double nilaiAkhir = (0.2 * nilaiTugas)
                          + (0.3 * nilaiUTS)
                          + (0.5 * nilaiUAS);

        // Menampilkan hasil
        System.out.println();
        System.out.println("===== HASIL DATA MAHASISWA =====");
        System.out.println("Nama        : " + nama);
        System.out.println("NPM         : " + npm);
        System.out.println("Nilai Tugas : " + nilaiTugas);
        System.out.println("Nilai UTS   : " + nilaiUTS);
        System.out.println("Nilai UAS   : " + nilaiUAS);
        System.out.println("Nilai Akhir : " + nilaiAkhir);

        input.close();
    }
}