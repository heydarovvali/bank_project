package leetcode;

public class ReverseLinkedList {
    public ListNode reverseList(ListNode head) {
        if(head == null){
            return head;
        }
        ListNode previous = null;  // Bu dəyişən əvvəlki node-u saxlayacaq.Tərsinə çevirmədə, son node-un .next-i null olmalıdır, yəni bu dəyişənlə onu quracağıq.
        ListNode current = head;   //Bu dəyişən hazırda baxdığımız node-u saxlayır.Əvvəlcə, təbii ki, başdan (head-dən) başlayırıq.
        ListNode next = current.next;   //Bu dəyişən növbəti node-u saxlayır.Çünki .next göstəricisini dəyişdirəndə, sonrakı node-u itirməməliyik.

        while(current != null){
            current.next = previous; //birinci addimda 1.next -> null  1 -> null
            previous = current; // birinci addimda prv=1
            current = next; //birinci addimda current =2
            if(next != null){
                next = current.next; // birinci addimda next = 3
            }
        }
        head = previous;
        return head;
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);

        ReverseLinkedList rll = new ReverseLinkedList();
        ListNode reversed = rll.reverseList(head);
        while (reversed != null) {
            System.out.print(reversed.val + " ");
            reversed = reversed.next;
        }
    }
}
