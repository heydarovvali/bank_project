package leetcode;

import java.util.Stack;

public class ValidParentheses {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        char[] chars = s.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            char currentChar = chars[i];
            if (currentChar == '(' || currentChar == '{' || currentChar == '[')
                stack.push(currentChar);
            else if (currentChar == ')' && !stack.isEmpty() && stack.peek() == '(')
                stack.pop();
            else if (currentChar == '}' && !stack.isEmpty() && stack.peek() == '{')
                stack.pop();
            else if (currentChar == ']' && !stack.isEmpty() && stack.peek() == '[')
                stack.pop();
            else
                return false;
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        ValidParentheses solution = new ValidParentheses();
        String test1 = "{[()]}";
        String test2 = "{[(])}";
        String test3 = "(({}[]))";
        String test4 = "(]";

        System.out.println("Test 1 : +" + solution.isValid(test1));
        System.out.println("Test 2 : +" + solution.isValid(test2));
        System.out.println("Test 3 : +" + solution.isValid(test3));
        System.out.println("Test 4 : +" + solution.isValid(test4));
    }
}
