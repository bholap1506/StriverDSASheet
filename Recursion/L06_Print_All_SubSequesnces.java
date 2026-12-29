import java.util.ArrayList;

public class L06_Print_All_SubSequesnces {

    private static void printSub(int[] nums, int idx, ArrayList<Integer> list) {

        if (idx >= nums.length) {
            System.out.println(list);
            return;
        }
        list.add(nums[idx]);
        printSub(nums, idx+1, list); // Take case
        list.remove(list.size()-1); // Remove Last ele BackTrack

        printSub(nums, idx+1, list);  // Not Take

    }
    public static void main(String[] args) {
        int[] nums = new int[] {3, 1, 2};
        // it always have 2^n where n is the number of elments 2^3 = 8
        // {} 3 1 2 31 12 312 13 32 

        ArrayList<Integer> list = new ArrayList<>();
        printSub(nums, 0, list);
    }
}
