package PriorityQueueExampleComparable;

import java.util.PriorityQueue;

public class Main {
    public static void main(String[] args) {
        PriorityQueue<Task> queue =new PriorityQueue<Task>();
        queue.offer(new Task("A",3));
        queue.offer(new Task("B",1));
        queue.offer(new Task("C",2));

        System.out.println(queue.poll());
        System.out.println(queue.poll());
        System.out.println(queue.poll());

        System.out.println(queue.peek());
    }
}
