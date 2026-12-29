import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * L10_SubSet_Sum
 *  2^n all possible subset
 * Input: nums = {3 1 2} n = 3
 * SubsetSum are {} = 0,
 *                   {3} = 3,
 *                   {1} = 1, 
 *                   {2} = 2, 
 *                   {3 1} = 4, 
 *                   {3 2} = 5
 *                   {1 2} = 3, 
 *                   {3 1 2} = 6
 * In Sorting order 0 1 2 3 4 5 6
 */

public class L10_SubSet_Sum_I_App2 {

    public static void solve(int idx, int sum, int[] nums, List<Integer> ans) {
        
        if (idx == nums.length) {
            ans.add(sum);
            return;
        }

        // Take and add Sum
        solve(idx+1, sum+nums[idx], nums, ans);

        // Not take just index + 1
        solve(idx+1, sum, nums, ans);
    }

    public static List<Integer> findSubSetSum(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        solve(0, 0, nums, ans);
        return ans;
        
    }
    public static void main(String[] args) {
        int[] nums = {3, 1, 2};
        
        List<Integer> ans = findSubSetSum(nums);
        Collections.sort(ans);
        // System.out.println(ans);
        ans.forEach(System.out::print);

        

    }
}
