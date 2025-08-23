package multi_thread_example;

public class FirstThread extends Thread {
    @Override
    public void run() {
        for (int i = 0; i <=5; i++) {
            System.out.println("First Thread: " + i);
            try {
                Thread.sleep(500);
            } catch (Exception e) {

            }
        }
    }
}
