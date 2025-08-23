package leetcode;

import java.util.Arrays;

public class ReverseString {
    public void reverseString(char[] s) {
        int start = 0;
        int end = s.length - 1;
        while(start < end){
            char ch = s[start];
            s[start] = s[end];
            s[end] = ch;
            start++;
            end--;

        }
    }

    public static void main(String[] args) {
        ReverseString rs = new ReverseString();
        char[] arr = {'h', 'e', 'l', 'l', 'o'};
        System.out.println("Əvvəl: " + Arrays.toString(arr));
        rs.reverseString(arr);
        System.out.println("Sonra: " + Arrays.toString(arr));
    }
}
