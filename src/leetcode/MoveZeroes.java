package leetcode;

import java.util.Arrays;

public class MoveZeroes {
    public void moveZeroes(int[] nums) {
        int index = 0;
        for(int i = 0;i < nums.length; i++){
            if(nums[i] != 0){
                nums[index] = nums[i];
                index++;
            }
        }
        for(int i = index;i < nums.length; i++){
            nums[i] = 0;
        }
    }

    public static void main(String[] args) {
        MoveZeroes obj = new MoveZeroes();
        int[] nums = {0, 1, 0, 3, 12};
        System.out.println("Əvvəl: " + Arrays.toString(nums));
        obj.moveZeroes(nums);
        System.out.println("Sonra: " + Arrays.toString(nums));

    }
}
