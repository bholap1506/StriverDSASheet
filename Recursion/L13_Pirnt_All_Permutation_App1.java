import java.util.ArrayList;
import java.util.List;

/**
 * L13_Pirnt_All_Permutation_App1
 * Using Swapping Technique
 * 
 */
public class L13_Pirnt_All_Permutation_App1 {
    private static List<List<Integer>> allPermutation(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        boolean[] freq = new boolean[nums.length];
        solve(nums, ans, new ArrayList<>(), freq);
        return ans;
    }
    public static void main(String[] args) {
        int [] nums = {1, 2, 3};
        List<List<Integer>> ans = allPermutation(nums);
        ans.forEach(System.out::println);
    }
    
}