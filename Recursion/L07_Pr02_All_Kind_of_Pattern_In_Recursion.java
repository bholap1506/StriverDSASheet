import java.util.ArrayList;
import java.util.List;

/**
 * L07_Pr02_All_Kind_of_Pattern_In_Recursion
 * Print any one SubSequence which sum is equal to target
 *  nums = 1 2 1 , t = 2
 *  print 1 1 or 2 
 */
public class L07_Pr02_All_Kind_of_Pattern_In_Recursion {

    public static boolean printSumCombo(int i, int[] nums, List<Integer> list, int sum, int n) {

        if (i == n) {
            if (sum == 2) {
                list.forEach(x -> System.out.print(x + " "));
                System.out.println();
                return true;
            }
            return false;
        }

        // Take case
        list.add(nums[i]);
        sum += nums[i];
        
        if (printSumCombo(i+1, nums, list, sum, n)) 
            return true;

        // Not take Case
        list.remove(list.size()-1);
        sum -= nums[i];

        if (printSumCombo(i+1, nums, list, sum, n)) 
            return true;
        
        // At the end not fount any combo
        return false;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 1};
        List<Integer> list = new ArrayList<>();
        boolean ans = printSumCombo(0, nums, list, 0, nums.length);
        System.out.println("Is Present: " + ans);
    }
    
}