package leetcode;

public class PalindromeNumber {
    private static boolean checkPalindrome(String num) {
        int left = 0;
        int right = num.length() - 1;
        while (left < right) {
            if (num.charAt(left) != num.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }
        String num = x + "";
        return checkPalindrome(num);
    }

    public boolean isPalindrome(String s) {
        return checkPalindrome(s);
    }

    public static void main(String[] args) {
        PalindromeNumber pn = new PalindromeNumber();
        int test1 = 121;
        int test2 = -121;
        int test3 = 123;

        String word = "azza";

        System.out.println(test1 + " palindromdur? " + pn.isPalindrome(test1)); // true
        System.out.println(test2 + " palindromdur? " + pn.isPalindrome(test2)); // false
        System.out.println(test3 + " palindromdur? " + pn.isPalindrome(test3)); // false
        System.out.println(pn.isPalindrome(word));
    }
}
