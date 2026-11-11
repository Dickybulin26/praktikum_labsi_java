import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Scanner input = new Scanner(System.in);
        // Mahasiswa mahasiswa = new Mahasiswa();

        // System.out.print("Masukkan nama  : ");
        // mahasiswa.nama = input.nextLine();

        // System.out.print("Masukkan NIM   : ");
        // mahasiswa.nim = input.nextLine();

        // System.out.print("Masukkan prodi : ");
        // mahasiswa.prodi = input.nextLine();

        // System.out.println();
        // System.out.println("Data Mahasiswa:");
        // System.out.println("Nama  : " + mahasiswa.nama);
        // System.out.println("NIM   : " + mahasiswa.nim);
        // System.out.println("Prodi : " + mahasiswa.prodi);

        // input.close();
        // 
        Hitung hitung = new Hitung();

        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan angka pertama: ");
        int a = input.nextInt();
        System.out.print("Masukkan angka kedua  : ");
        int b = input.nextInt();
        
        int total = hitung.tambah(a, b);
        System.out.println("Hasil penjumlahan: " + total);

        int kurang = hitung.kurang(a, b);
        System.out.println("Hasil pengurangan: " + kurang);

        int kali = hitung.kali(a, b);
        System.out.println("Hasil perkalian: " + kali);

        int bagi = hitung.bagi(a, b);
        System.out.println("Hasil pembagian: " + bagi);

        int pangkat = hitung.pangkat(a, b);
        System.out.println("Hasil pangkat: " + pangkat);

        int modulus = hitung.modulus(a, b);
        System.out.println("Hasil modulus: " + modulus);
    }
}

class Hitung {
    int tambah(int a, int b) {
        return a + b;
    }

    int kurang(int a, int b) {
        return a - b;
    }

    int kali(int a, int b) {
        return a * b;
    }

    int bagi(int a, int b) {
        return a / b;
    }

    int pangkat(int a, int b) {
        return (int) Math.pow(a, b);
    }

    int modulus(int a, int b) {
        return a % b;
    }
}

// class Mahasiswa {
//     String nama;
//     String nim;
//     String prodi;

//     static void sapa(Mahasiswa mahasiswa){
//         System.out.println("Halo " + mahasiswa.nama);
//     }

//     void tampilkanData(){
//         System.out.println("Nama  : " + nama);
//         System.out.println("NIM   : " + nim);
//         System.out.println("Prodi : " + prodi);
//     }
// }

// public class StaticContoh {
//     public static void main(String[] args) {
//         Mahasiswa mahasiswa = new Mahasiswa();
//         Mahasiswa.sapa(mahasiswa);
//     }
// }

