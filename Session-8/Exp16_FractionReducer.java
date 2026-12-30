/**
 * CSA0904 - Programming in Java | Session 8 - Lab Experiment 16
 * Fraction Class with Constructors: Reduce fractions to simplest form via Euclidean GCD.
 */

class Fraction {
    private int numerator;
    private int denominator;

    // Default constructor: 0/1
    public Fraction() {
        this(0, 1);
    }

    // Single-argument constructor: whole number n/1
    public Fraction(int wholeNumber) {
        this(wholeNumber, 1);
    }

    // Parameterized constructor with GCD reduction
    public Fraction(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Denominator cannot be zero.");
        }
        // Keep negative sign on numerator
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
        int g = gcd(Math.abs(numerator), Math.abs(denominator));
        this.numerator = numerator / g;
        this.denominator = denominator / g;
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return (a == 0) ? 1 : a;
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }
}

public class Exp16_FractionReducer {
    public static void main(String[] args) {
        System.out.println("=== Exp 16: Fraction Reducer via Euclidean GCD ===");

        int[][] samples = {
            {12, 18},
            {42, 56},
            {-24, 36},
            {15, -25},
            {0, 9},
            {17, 13}
        };

        for (int[] pair : samples) {
            Fraction f = new Fraction(pair[0], pair[1]);
            System.out.printf("Input: %3d / %-3d  -->  Reduced: %s%n", pair[0], pair[1], f);
        }

        Fraction whole = new Fraction(7);
        System.out.printf("Single-arg Fraction(7) --> %s%n", whole);

        try {
            new Fraction(5, 0);
        } catch (IllegalArgumentException ex) {
            System.out.println("Validation Check (5/0): Caught -> " + ex.getMessage());
        }
    }
}
