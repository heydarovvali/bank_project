package leetcode;

public class RemoveElement {
    public int removeElement(int[] nums, int val) {
        int len = nums.length;
        int i = 0;
        while (i < len) {
            if (nums[i] == val) {
                nums[i] = nums[len - 1];
                len--;
            } else {
                i++;
            }
        }
        return len;
    }

    public static void main(String[] args) {
        int[] nums = {0, 1, 2, 2, 3, 0, 4, 2};
        int val = 2; // silinəcək dəyər

        RemoveElement obj = new RemoveElement();
        int k = obj.removeElement(nums, val);
        System.out.println("Yeni uzunluq: " + k);
        System.out.print("Qalan elementlər: ");

        for (int i = 0; i < k; i++) {
           System.out.print(nums[i] + " ");
        }
    }
}
