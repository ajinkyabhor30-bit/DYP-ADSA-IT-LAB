import java.util.*;

class SparseMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] a = {
                {0, 0, 3},
                {4, 0, 0},
                {0, 5, 0}
        };

        int[][] sparse = new int[10][3];
        int k = 1;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (a[i][j] != 0) {
                    sparse[k][0] = i;
                    sparse[k][1] = j;
                    sparse[k][2] = a[i][j];
                    k++;
                }
            }
        }

        sparse[0][0] = 3;
        sparse[0][1] = 3;
        sparse[0][2] = k - 1;

        System.out.println("Sparse Matrix:");
        for (int i = 0; i < k; i++) {
            System.out.println(sparse[i][0] + " "
                    + sparse[i][1] + " "
                    + sparse[i][2]);
        }

        System.out.println("\nTranspose:");
        for (int col = 0; col < sparse[0][1]; col++) {
            for (int i = 1; i < k; i++) {
                if (sparse[i][1] == col) {
                    System.out.println(sparse[i][1] + " "
                            + sparse[i][0] + " "
                            + sparse[i][2]);
                }
            }
        }
    }
}