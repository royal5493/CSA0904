/**
 * CSA0904 - Programming in Java | Session 5 - MILA Activity: Pattern Coding Puzzle
 * Nested loop patterns: Star Pyramid, Floyd's Triangle, and Diamond.
 * Student: N.Jashwanth Royal | Register No: 192424256
 */
public class PatternPuzzleDemo {

    static void printPyramid(int rows) {
        System.out.println("1. Star Pyramid (rows=" + rows + "):");
        for (int i = 1; i <= rows; i++) {
            for (int s = 1; s <= rows - i; s++) System.out.print(" ");
            for (int k = 1; k <= 2 * i - 1; k++) System.out.print("*");
            System.out.println();
        }
    }

    static void printFloydsTriangle(int rows) {
        System.out.println("\n2. Floyd's Triangle (rows=" + rows + "):");
        int num = 1;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.printf("%3d", num++);
            }
            System.out.println();
        }
    }

    static void printDiamond(int n) {
        System.out.println("\n3. Diamond Pattern (half-height=" + n + "):");
        for (int i = 1; i <= n; i++) {
            for (int s = 1; s <= n - i; s++) System.out.print(" ");
            for (int k = 1; k <= 2 * i - 1; k++) System.out.print("*");
            System.out.println();
        }
        for (int i = n - 1; i >= 1; i--) {
            for (int s = 1; s <= n - i; s++) System.out.print(" ");
            for (int k = 1; k <= 2 * i - 1; k++) System.out.print("*");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Session 5 MILA Activity: Pattern Coding Puzzle ===");
        printPyramid(5);
        printFloydsTriangle(5);
        printDiamond(4);
    }
}
