/**
 * CSA0904 - Programming in Java | Session 6 - Lab Exp 11
 * Two Sum: Find indices of two elements in an array that add up to a given target in O(n) time.
 * Student: N.Jashwanth Royal | Register No: 192424256
 */
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Exp11_TwoSum {

    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (seen.containsKey(complement)) {
                return new int[]{seen.get(complement), i};
            }
            seen.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        System.out.println("=== Lab Exp 11: Two Sum (O(n) HashMap) ===");
        int[][] arrays = {
            {2, 7, 11, 15},
            {3, 2, 4},
            {3, 3},
            {-5, 1, 8, 12, 4}
        };
        int[] targets = {9, 6, 6, 7};

        for (int t = 0; t < arrays.length; t++) {
            int[] res = twoSum(arrays[t], targets[t]);
            System.out.printf("  nums=%-18s target=%2d -> indices=%s (values: %d + %d = %d)%n",
                Arrays.toString(arrays[t]), targets[t], Arrays.toString(res),
                arrays[t][res[0]], arrays[t][res[1]], targets[t]);
        }
    }
}
