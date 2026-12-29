/**
 * CSA0904 - Programming in Java | Session 5 - Lab Exp 9
 * Print all prime numbers in a given range [L, R] using the Sieve of Eratosthenes.
 * Student: N.Jashwanth Royal | Register No: 192424256
 */
import java.util.Arrays;

public class Exp9_SieveOfEratosthenes {

    public static void printPrimesInRange(int low, int high) {
        if (high < 2 || low > high) {
            System.out.println("No prime numbers in range [" + low + ", " + high + "]");
            return;
        }
        boolean[] isPrime = new boolean[high + 1];
        Arrays.fill(isPrime, true);
        isPrime[0] = false;
        isPrime[1] = false;

        for (int p = 2; p * p <= high; p++) {
            if (isPrime[p]) {
                for (int multiple = p * p; multiple <= high; multiple += p) {
                    isPrime[multiple] = false;
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        int count = 0;
        for (int i = Math.max(2, low); i <= high; i++) {
            if (isPrime[i]) {
                if (count > 0) sb.append(", ");
                sb.append(i);
                count++;
            }
        }
        System.out.println("Primes in [" + low + ", " + high + "] (" + count + " found):");
        System.out.println("  " + sb);
    }

    public static void main(String[] args) {
        System.out.println("=== Lab Exp 9: Sieve of Eratosthenes ===");
        printPrimesInRange(1, 50);
        printPrimesInRange(50, 100);
    }
}
