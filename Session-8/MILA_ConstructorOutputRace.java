/**
 * CSA0904 - Programming in Java | Session 8
 * MILA Activity: Constructor Output Race
 * Demonstrates Default, Parameterized, Overloaded, this() Chaining, and Copy Constructors.
 */

class CourseModule {
    private String code;
    private String title;
    private int credits;

    // 1. Default constructor chaining via this() to 3-arg constructor
    public CourseModule() {
        this("CSA0000", "Untitled Module", 3);
        System.out.println("  [Trace] Default Constructor body finished");
    }

    // 2. Overloaded 2-arg constructor chaining via this() to 3-arg constructor
    public CourseModule(String code, String title) {
        this(code, title, 4);
        System.out.println("  [Trace] 2-Arg Constructor body finished");
    }

    // 3. Primary 3-arg Parameterized constructor
    public CourseModule(String code, String title, int credits) {
        this.code = code;
        this.title = title;
        this.credits = credits;
        System.out.printf("  [Trace] 3-Arg Constructor -> (%s, %s, %d credits)%n", code, title, credits);
    }

    // 4. Copy constructor
    public CourseModule(CourseModule other) {
        this.code = other.code;
        this.title = other.title + " (Copy)";
        this.credits = other.credits;
        System.out.printf("  [Trace] Copy Constructor -> Cloned from %s%n", other.code);
    }

    @Override
    public String toString() {
        return String.format("CourseModule[%s | %s | %d credits]", code, title, credits);
    }
}

public class MILA_ConstructorOutputRace {
    public static void main(String[] args) {
        System.out.println("=== Session 8 MILA: Constructor Output Race ===");

        System.out.println("\nStep 1: new CourseModule()");
        CourseModule m1 = new CourseModule();
        System.out.println("  Result: " + m1);

        System.out.println("\nStep 2: new CourseModule(\"CSA0904\", \"Programming in Java\")");
        CourseModule m2 = new CourseModule("CSA0904", "Programming in Java");
        System.out.println("  Result: " + m2);

        System.out.println("\nStep 3: new CourseModule(\"CSA0905\", \"Data Structures\", 4)");
        CourseModule m3 = new CourseModule("CSA0905", "Data Structures", 4);
        System.out.println("  Result: " + m3);

        System.out.println("\nStep 4: new CourseModule(m2) [Copy Constructor]");
        CourseModule m4 = new CourseModule(m2);
        System.out.println("  Result: " + m4);
    }
}
