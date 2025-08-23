package leetcode;

public class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val)
    { this.val = val; };

    ListNode(int val, ListNode next)
    { this.val = val; this.next = next; }
}

class RemoveDuplicates {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode current = head;
        while(current != null && current.next !=null){
            if(current.val == current.next.val){
                current.next = current.next.next;
            }
            else{
                current = current.next;
            }
        }
        return head;
    }

    public static void main(String[] args) {
        // Test siyahısı: 1 → 1 → 2 → 3 → 3
        ListNode head = new ListNode(1);
        head.next = new ListNode(1);
        head.next.next = new ListNode(2);
        head.next.next.next = new ListNode(3);
        head.next.next.next.next = new ListNode(3);

        RemoveDuplicates obj = new RemoveDuplicates();
        ListNode result = obj.deleteDuplicates(head);

        // Çap etmək üçün
        while (result != null) {
            System.out.print(result.val + " ");
            result = result.next;
        }
    }
}
