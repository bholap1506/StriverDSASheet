import java.util.ArrayList;
import java.util.List;

/**
 * L07_Pr03_All_Kind_of_Pattern_In_Recursion
 * Print All SubArray With Sum equals K
 * 1, 2, 1, 3, 2 k = 3
 * [1, 2], [2, 1], [3]
 */
public class L07_Pr03_All_Kind_of_Pattern_In_Recursion {

    public static void printSubarrays(int[] nums, int st, int end, int sum, int k, List<Integer> list) {
        
        // All sting indices are processed
        if (st == nums.length) {
            return;
        }

         // Current subarray is finished
        if (end == nums.length) {
            printSubarrays(nums, st + 1, st + 1, 0, k,
                    new ArrayList<>());
            return;
        }

        // Include current element
        list.add(nums[end]);
        sum += nums[end];

        if (sum == k) {
            System.out.println(list);
        }

        // Move to next ending index
        printSubarrays(nums, st, end + 1, sum, k, list);
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 1, 3, 2};
        int k = 3;



        printSubarrays(nums, 0, 0, 0, k, new ArrayList<>());
    }   
}