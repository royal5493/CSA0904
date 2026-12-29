/**
 * CSA0904 - Programming in Java | Session 6 - Lab Exp 12
 * Rotate an N x N matrix by 90 degrees clockwise IN PLACE (O(1) extra space).
 * Algorithm: (1) Transpose matrix across main diagonal, (2) Reverse each row.
 * Student: N.Jashwanth Royal | Register No: 192424256
 */
import java.util.Arrays;

public class Exp12_RotateMatrix90 {

    public static void rotate90Clockwise(int[][] matrix) {
        int n = matrix.length;
        // Step 1: Transpose in place
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int tmp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = tmp;
            }
        }
        // Step 2: Reverse each row in place
        for (int i = 0; i < n; i++) {
            int left = 0, right = n - 1;
            while (left < right) {
                int tmp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = tmp;
                left++;
                right--;
            }
        }
    }

    static void printMatrix(String label, int[][] m) {
        System.out.println(label);
        for (int[] row : m) {
            System.out.println("  " + Arrays.toString(row));
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Lab Exp 12: Rotate Matrix 90 Degrees Clockwise In-Place ===");
        int[][] mat = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        printMatrix("Original 3x3 Matrix:", mat);
        rotate90Clockwise(mat);
        printMatrix("After 90-Degree Clockwise In-Place Rotation:", mat);
    }
}
