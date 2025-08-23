package data_structure_example;

import java.util.LinkedList;
import java.util.Queue;

public class QueueExample {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<String>();
        queue.offer("Java");
        queue.offer("Python");
        queue.offer("C++");

        System.out.println(queue.poll());
        System.out.println(queue.poll());

        //System.out.println(queue);
    }
}
