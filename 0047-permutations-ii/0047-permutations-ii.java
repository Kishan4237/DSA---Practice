
import java.util.*;

class Solution {

    List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> permuteUnique(int[] nums) {

        Arrays.sort(nums);

        boolean[] used = new boolean[nums.length];

        backtrack(nums, new ArrayList<>(), used);

        return result;
    }

    public void backtrack(int[] nums,
                          List<Integer> current,
                          boolean[] used) {

        // Base case
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            // Already used element
            if (used[i]) {
                continue;
            }

            // Skip duplicate permutations
            if (i > 0 &&
                nums[i] == nums[i - 1] &&
                !used[i - 1]) {

                continue;
            }

            // Choose element
            used[i] = true;
            current.add(nums[i]);

            // Explore
            backtrack(nums, current, used);

            // Backtrack
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }
}
