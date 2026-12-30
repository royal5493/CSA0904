/**
 * CSA0904 - Programming in Java | Session 8 - Lab Experiment 15
 * Time Class with Constructors: Add two Time objects with HH:MM normalization.
 */

class Time {
    private int hours;
    private int minutes;

    // Default constructor
    public Time() {
        this(0, 0);
    }

    // Parameterized constructor with normalization
    public Time(int hours, int minutes) {
        int totalMinutes = hours * 60 + minutes;
        if (totalMinutes < 0) {
            totalMinutes = 0;
        }
        this.hours = totalMinutes / 60;
        this.minutes = totalMinutes % 60;
    }

    // Copy constructor
    public Time(Time other) {
        this.hours = other.hours;
        this.minutes = other.minutes;
    }

    public Time add(Time other) {
        return new Time(this.hours + other.hours, this.minutes + other.minutes);
    }

    public String format24Hour() {
        int dayCarry = hours / 24;
        int normalizedHour = hours % 24;
        if (dayCarry > 0) {
            return String.format("%02d:%02d (+%d day)", normalizedHour, minutes, dayCarry);
        }
        return String.format("%02d:%02d", normalizedHour, minutes);
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d", hours, minutes);
    }
}

public class Exp15_TimeAddition {
    public static void main(String[] args) {
        System.out.println("=== Exp 15: Time Addition with HH:MM Normalization ===");

        Time t1 = new Time(2, 45);
        Time t2 = new Time(1, 35);
        Time sum1 = t1.add(t2);
        System.out.printf("Case 1: %s + %s = %s (24h: %s)%n", t1, t2, sum1, sum1.format24Hour());

        Time t3 = new Time(14, 50);
        Time t4 = new Time(11, 25);
        Time sum2 = t3.add(t4);
        System.out.printf("Case 2: %s + %s = %s (24h: %s)%n", t3, t4, sum2, sum2.format24Hour());

        Time t5 = new Time(0, 125); // Constructor normalization test
        Time t6 = new Time(t5);     // Copy constructor test
        Time sum3 = t5.add(t6);
        System.out.printf("Case 3 (Normalized 0h 125m + Copy): %s + %s = %s%n", t5, t6, sum3);
    }
}
