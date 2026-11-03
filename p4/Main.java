/**
 * Main
 */
public class Main {

    public static void main(String[] args) {
        // try-catch
        // try {
        //     // int hasil = 10/0;
        //     int hasil = Integer.parseInt("abc");
        //     System.out.println(hasil + " adalah hasil dari parsing");
        // } catch (NumberFormatException e) {
        //     System.out.println(e.getMessage());
        // }

        // multiple catch
        // try {
        //     int[] angka = {10, 20, 30};
        //     System.out.println(angka[2]);

        //     int hasil = 10/0;
        //     System.out.println(hasil);
        // } catch (ArithmeticException e) {
        //     System.out.println("indeks array diluar batas" + e.getMessage());
        // } catch (ArrayIndexOutOfBoundsException e) {
        //     System.out.println("indeks array diluar batas" + e.getMessage());
        // }

        // finally
        // String str = null;
        // System.out.println(str);

        // try {
        //     System.out.println(str.length());
        // } catch (NullPointerException e) {
        //     System.out.println(e.getMessage());
        // } finally {
        //     System.out.println("ini block finally");
        // }

        // Throw
        // String nama;

        // try {
        //     nama = null;
        //     if (nama == null || nama.isEmpty()) {
        //         throw new IllegalArgumentException("nama tidak boleh kosong");
        //     }
        //     System.out.println("nama: " + nama);
        // } catch (IllegalArgumentException e) {
        //     System.out.println(e.getMessage());
        // }
        //

        // throws
        // try {
        //     periksaUmur(33);
        // } catch (Exception e) {
        //     System.out.println(e.getMessage());
        // }
        //

        // LATIHAN
        periksaNama();

        System.out.println("program selesai");
    }

    // throws
    static void periksaUmur(int umur) throws Exception {
        if (umur < 20) {
            throw new Exception("umur tidak mencukupi");
        }
        System.out.println("umur " + umur + " memenuhi syarat");
    }

    // LATIHAN
    static void periksaNama() {
        String nama;

        try {
            nama = "Ipull";
            if (nama == null || nama.isEmpty()) {
                throw new IllegalArgumentException("nama tidak boleh kosong");
            }
            System.out.println("nama: " + nama);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("periksa nama selesai");
        }
    }
}
