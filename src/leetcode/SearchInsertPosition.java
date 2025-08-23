package leetcode;

public class SearchInsertPosition {
    public int searchInsert(int[] nums, int target) {
        int mid;
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            }
            if (target < nums[mid]) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    public static void main(String[] args) {
        SearchInsertPosition searchInsert = new SearchInsertPosition();

        int[] nums1 = {1, 3, 5, 6};
        int target1 = 5;
        System.out.println("Index for target " + target1 + " is: " + searchInsert.searchInsert(nums1, target1));
        // Output: 2

        int[] nums2 = {1, 3, 5, 6};
        int target2 = 2;
        System.out.println("Index for target " + target2 + " is: " + searchInsert.searchInsert(nums2, target2));
        // Output: 1

        int[] nums3 = {1, 3, 5, 6};
        int target3 = 7;
        System.out.println("Index for target " + target3 + " is: " + searchInsert.searchInsert(nums3, target3));
        // Output: 4

        int[] nums4 = {1, 3, 5, 6};
        int target4 = 0;
        System.out.println("Index for target " + target4 + " is: " + searchInsert.searchInsert(nums4, target4));
        // Output: 0
    }
}

