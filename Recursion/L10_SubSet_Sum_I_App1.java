import java.util.ArrayList;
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
public class L10_SubSet_Sum_I_App1 {

    private static void solve(int idx, int sum, int[] nums, List<Integer> ans, List<Integer> list) {

        // Store the sum of every current subset
            ans.add(sum);

        for (int i = idx; i < nums.length; i++) {

            // list.add(nums[i]); // Basically you don't need to list
            solve(i+1, sum+nums[i], nums, ans, list);
            // list.remove(list.size()-1); just add sum
        }
    }
    
    private static List<Integer> printAllSubSetSum(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        solve(0, 0, nums, ans, new ArrayList<>());
        return ans;
    }
    public static void main(String[] args) {
        int[] nums = {3, 1, 2};

        List<Integer> ans = printAllSubSetSum(nums);
        System.out.println(ans);

        int a = 1 << nums.length;   // 2^3 = 8
        System.out.println(a);
        

    }
    
}