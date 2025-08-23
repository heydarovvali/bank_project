package leetcode;

import java.util.HashMap;
import java.util.Map;

public class ContainsDuplicate2 {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i = 0;i < nums.length;i++){
            if(!map.containsKey(nums[i])){
                map.put(nums[i],i);
            }
            else{
                int diff = Math.abs(map.get(nums[i])-i);
                if(diff <=k){
                    return true;
                }
                else{
                    map.put(nums[i],i);
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        ContainsDuplicate2 solution = new ContainsDuplicate2();
        int[] nums1 = {1, 2, 3, 1};
        int k1 = 3;  // 0-3=2
        System.out.println("Test 1: " + solution.containsNearbyDuplicate(nums1, k1));  //true
        int[] nums2 = {1, 0, 1, 1};
        int k2 = 1;  // 0-2=2  0-3=3   2-3=1  true
        System.out.println("Test 2: " + solution.containsNearbyDuplicate(nums2, k2));  //true
        int[] nums3 = {1, 2, 3, 1, 2, 3};
        int k3 = 2;  // 0-3=3   1-4=3   2-5=3  false
        System.out.println("Test 3: " + solution.containsNearbyDuplicate(nums3, k3));  //false

    }
}
