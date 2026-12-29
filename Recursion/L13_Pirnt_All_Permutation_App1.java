import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * L13_Pirnt_All_Permutation_App1
 * Using Swapping Technique
 * 
 */
public class L13_Pirnt_All_Permutation_App1 {
    private static void swap(int i, int j, int[] nums) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    private static void solve(int idx, int[] nums, List<int[]> ans) {

        // We get one 
        if (idx == nums.length) {
            int[] newArr = Arrays.copyOf(nums, idx);
            ans.add(newArr);
        }

        for (int i = idx; i < nums.length; i++) {
            
            // 1. Swap
            swap(idx, i, nums);

            // 2. Recursion: Fix the next index
            solve(idx + 1, nums, ans);

            // 3. Backtrack: Restore original array
            swap(idx, i, nums);
        }
    }
    private static List<int[]> allPermutation(int[] nums) {
        List<int[]> ans = new ArrayList<>();
        solve(0, nums, ans);
        return ans;
    }
    public static void main(String[] args) {
        int [] nums = {1, 2, 3};
        List<int[]> ans = allPermutation(nums);
        ans.forEach(a -> System.out.println(Arrays.toString(a)));
    }
    
}