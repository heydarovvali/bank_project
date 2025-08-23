package leetcode;

public class StringPractice {
    public static void main(String[] args) {
        String s = "Hello";
        String s1 = "Hello";
        String s2 = "World";
        String s3 = "Hello" + "World";
        String s5 = s + "World";
        String s6 = s1 + s2;
        System.out.println(s == s1);
        System.out.println(s3 == s5);
        System.out.println(s5 == s6);
    }
}
