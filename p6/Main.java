public class Main {

    public static void main(String[] args) {
        // Array
        // String nama[] = { "udin", "jamal", "rafi", "rifky", "bagus" };

        // System.out.println("nama: " + nama[3]);
        // System.out.println("nama: " + nama[1]);
        // System.out.println("nama: " + nama[2]);

        // for (String n : nama) {
        //     System.out.println("nama: " + n);
        // }

        // int[] numbers = { 1, 2, 3, 4, 5 };

        // for (int number : numbers) {
        //     System.out.println("nilai: " + (number + 1));
        // }
        //
        //
        // array 2 dimensi string
        // String[][] nama2D = { { "udin", "jamal" }, { "rafi", "rifky" }, { "bagus" } };

        // System.out.println("nama: " + nama2D[0][0]);
        // System.out.println("nama: " + nama2D[1][1]);

        // for (int i = 0; i < nama2D.length; i++) {
        //     System.out.println("nama: " + nama2D[i][0]);
        //     System.out.println("nama: " + nama2D[i][1]);
        // }
        //

        // array 2 dimensi int
        // int[][] numbers2D = {
        //     { 1, 2, 3 },
        //     { 4, 5, 6 },
        // };

        // for (int i = 0; i < numbers2D.length; i++) {
        //     for (int j = 0; j < numbers2D[i].length; j++) {
        //         System.out.println("nilai: " + numbers2D[i][j] + " ");
        //     }
        //     System.out.println();
        // }

        // array 3 dimensi
        // array 3 dimensi
        int[][][] numbers3D = {
            {
                { 1, 2, 3 },
                { 4, 5, 6 },
            },
            {
                { 7, 8, 9 },
                { 10, 11, 12 },
            },
        };
        
        // matriks
        for (int i = 0; i < numbers3D.length; i++) {
            System.out.println("layer: " + i);
            for (int j = 0; j < numbers3D[i].length; j++) {        // iterasi baris
                for (int k = 0; k < numbers3D[i][j].length; k++) { // iterasi kolom
                    System.out.print(numbers3D[i][j][k] + " ");
                }
                System.out.println();
            }
            System.out.println(); 
        }
    }
}
