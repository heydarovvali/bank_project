package data_structure_example;

import java.util.PriorityQueue;

public class PriorityQueueExample {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.add(10);
        pq.add(5);
        pq.add(15);

        System.out.println(pq.poll());  //Ən kiçik elementi çıxarırıq 5, çünki ən aşağı prioritetə malikdir

        System.out.println(pq);
    }
}
