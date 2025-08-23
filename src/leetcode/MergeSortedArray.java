package leetcode;

import java.util.Arrays;

public class MergeSortedArray {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1 = m - 1;  // 2
        int p2 = n - 1;  // 2
        int p3 = nums1.length - 1;
        while(p3 >= 0){


            int element1;
            if (p1 >= 0) {
                element1 = nums1[p1];
            } else {
                element1 = Integer.MIN_VALUE;
            }

            int element2;
            if (p2 >= 0) {
                element2 = nums2[p2];
            } else {
                element2 = Integer.MIN_VALUE;
            }



            if(element1 > element2){
                nums1[p3] = element1;
                p3--;
                p1--;

            }
            else{
                nums1[p3] = element2;
                p3--;
                p2--;
            }
        }
    }

    public static void main(String[] args) {
        MergeSortedArray mergeSortedArray = new MergeSortedArray();
        int[] nums1 = new int[]{1, 3, 5, 0, 0, 0};
        int m = 3;
        int[] nums2 = new int[]{2, 4, 6};
        int n = 3;

        mergeSortedArray.merge(nums1, m, nums2, n);
        System.out.println("Birləşdirilmiş massiv: " + Arrays.toString(nums1));

    }
}
