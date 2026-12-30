/**
 * Problem: The King's Diagonal Mosaic
 * Concept: Toeplitz Matrix
 * Solved during: ByteOne SuperPacc Daily Assessment 007
 * Date: December 30, 2026
 */
public class ToeplitzMatrix {
    public static boolean isToeplitzMatrix(int[][] matrix, int m, int n) {
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][j] != matrix[i - 1][j - 1]) {
                    return false;
                }
            }
        }
        return true;
    }
}
