package leetcode;

import java.util.Arrays;

public class CountingBits {
    public int[] countBits(int n) {
        int[] ans = new int[n + 1];
        ans[0] = 0;
        for (int i = 0; i <= n; i++) {
            String binary = Integer.toBinaryString(i);
            int one_count = countOnes(binary);
            ans[i] = one_count;
        }
        return ans;
    }

    private int countOnes(String num) {
        int count = 0;
        for (int i = 0; i < num.length(); i++) {
            if (num.charAt(i) == '1') {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        CountingBits cb = new CountingBits();
        int n = 5;
        int[] result = cb.countBits(n);
        System.out.println("N = " + n);
        System.out.println("Count of 1s in binary representations:");
        System.out.println(Arrays.toString(result));
    }
}
