package leetcode;

import java.util.ArrayList;
import java.util.List;

public class PalindromeLinkedList {
    public boolean isPalindrome(ListNode head) {
        if(head ==null){
            return true;
        }
        List<Integer> list = new ArrayList<>();
        ListNode current = head;
        while(current !=null){
            list.add(current.val);
            current = current.next;
        }
        int left = 0;
        int right = list.size() - 1;
        while(left < right){
            if(list.get(left) != list.get(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        PalindromeLinkedList pll = new PalindromeLinkedList();
        ListNode head1 = new ListNode(1);
        head1.next = new ListNode(2);
        head1.next.next = new ListNode(2);
        head1.next.next.next = new ListNode(1);
        System.out.println("Test 1 (should be true): " + pll.isPalindrome(head1));

        ListNode head2 = new ListNode(1);
        head2.next = new ListNode(2);
        System.out.println("Test 2 (should be false): " + pll.isPalindrome(head2));

        ListNode head3 = new ListNode(1);
        System.out.println("Test 3 (should be true): " + pll.isPalindrome(head3));

        System.out.println("Test 4 (empty list, should be true): " + pll.isPalindrome(null));
    }
}
