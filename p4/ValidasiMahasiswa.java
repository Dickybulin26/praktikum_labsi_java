/**
 * ValidasiMahasiswa
 *
 * Program sederhana untuk memvalidasi data mahasiswa (nama dan umur)
 * menggunakan exception handling: throw, try, catch, dan finally.
 */
public class ValidasiMahasiswa {

    /**
     * Memvalidasi data mahasiswa.
     * Melempar IllegalArgumentException jika nama kosong
     * atau umur kurang dari 17 tahun.
     */
    static void validasiMahasiswa(String nama, int umur) {
        try {
            // Validasi nama: tidak boleh null atau kosong
            if (nama == null || nama.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Nama mahasiswa tidak boleh kosong!");
            }

            // Validasi umur: minimal 17 tahun
            if (umur < 17) {
                throw new IllegalArgumentException(
                        "Umur mahasiswa minimal 17 tahun!");
            }

            // Jika seluruh data valid, tampilkan nama dan umur
            System.out.println("Data mahasiswa valid.");
            System.out.println("Nama: " + nama);
            System.out.println("Umur: " + umur + " tahun");
        } catch (IllegalArgumentException e) {
            // Menangani exception yang dilempar di atas
            System.out.println("Validasi gagal: " + e.getMessage());
        } finally {
            // Selalu dijalankan, baik data valid maupun tidak valid
            System.out.println("Proses validasi selesai.");
        }
    }

    public static void main(String[] args) {
        // Variabel data mahasiswa
        String nama = "Sekala";
        int umur = 20;

        // Variasi 1: data valid
        validasiMahasiswa(nama, umur);
        System.out.println();

        // Variasi 2: nama kosong
        nama = "";
        validasiMahasiswa(nama, umur);
        System.out.println();

        // Variasi 3: umur kurang dari 17 tahun
        nama = "Sekala";
        umur = 16;
        validasiMahasiswa(nama, umur);
    }
}
