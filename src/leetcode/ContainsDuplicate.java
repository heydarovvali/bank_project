package leetcode;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (set.contains(nums[i])) {
                return true;
            }
            set.add(nums[i]);
        }
        return false;
    }

    public static void main(String[] args) {
        ContainsDuplicate checker = new ContainsDuplicate();
        int[] nums1 = {1, 2, 3, 1};
        System.out.println("nums1: " + checker.containsDuplicate(nums1));
        int[] nums2 = {1, 2, 3, 4};
        System.out.println("nums2: " + checker.containsDuplicate(nums2));
        int[] nums3 = {1, 1, 1, 3, 3, 4, 3, 2, 4, 2};
        System.out.println("nums3: " + checker.containsDuplicate(nums3));

    }
}
