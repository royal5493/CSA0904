/**
 * CSA0904 - Programming in Java | Session 6 - MILA Array Debug Hunt, Jagged Arrays, Arrays Class & CLI Args
 * Student: N.Jashwanth Royal | Register No: 192424256
 */
import java.util.Arrays;

public class ArrayDebugHuntAndCliDemo {

    public static void main(String[] args) {
        System.out.println("=== Session 6: Array Debug Hunt (Fixed), Jagged Arrays, Arrays Class & CLI Args ===");

        // 1. Fixed Bug 1 (Off-by-one: i < scores.length instead of i <= scores.length)
        int[] scores = {88, 72, 95, 64, 91};
        int sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum += scores[i];
        }
        System.out.println("1. [Bug 1 Fixed - Off-by-one] Sum of scores = " + sum + ", Avg = " + (sum / (double) scores.length));

        // 2. Fixed Bug 2 (Wrong bounds & Uninitialized array)
        int[] initialized = new int[4];
        Arrays.fill(initialized, 10);
        initialized[3] = 40; // valid last index is length - 1
        System.out.println("2. [Bug 2 & 3 Fixed - Init & Bounds] Array = " + Arrays.toString(initialized));

        // 3. Jagged Array (variable-length rows per hospital shift)
        String[][] doctorSlots = {
            {"09:00", "09:30", "10:00"},
            {"10:00", "11:00"},
            {"14:00", "14:30", "15:00", "15:30"}
        };
        System.out.println("3. Jagged Array (Doctor Shift Slots):");
        for (int i = 0; i < doctorSlots.length; i++) {
            System.out.println("   Doctor " + (i + 1) + " (" + doctorSlots[i].length + " slots): " + Arrays.toString(doctorSlots[i]));
        }

        // 4. java.util.Arrays utility methods
        int[] sorted = Arrays.copyOf(scores, scores.length);
        Arrays.sort(sorted);
        int idx = Arrays.binarySearch(sorted, 91);
        System.out.println("4. Arrays.sort -> " + Arrays.toString(sorted) + " | binarySearch(91) -> index " + idx);

        // 5. Command-line arguments
        System.out.println("5. Command-Line Arguments received (" + args.length + "): " + Arrays.toString(args));
    }
}
