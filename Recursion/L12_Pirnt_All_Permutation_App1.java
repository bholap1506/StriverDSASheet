import java.util.ArrayList;
import java.util.List;

/**
 * L13_Pirnt_All_Permutation_App1
 * Using extra freq map or Array
 * 
 */
public class L12_Pirnt_All_Permutation_App1 {

    private static void solve(int[] nums, List<List<Integer>> ans, List<Integer> list, boolean[] freq) {

        // if size == n we get one permutations
        if (list.size() == nums.length) {
            ans.add(new ArrayList<>(list));
        }

        for (int i = 0; i < nums.length; i++) {

            // if not picked then call do this
            if (!freq[i]) {
                freq[i] = true; // mark picked
                list.add(nums[i]); // add to the list
                solve(nums, ans, list, freq); // call recursion
                freq[i] = false;    // mark unpicked
                list.remove(list.size()-1); // remove from the list
            }
        }
    }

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
