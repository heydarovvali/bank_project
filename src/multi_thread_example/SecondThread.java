package multi_thread_example;

public class SecondThread extends Thread {
    @Override
    public void run() {
        for (int i = 0; i <=5; i++) {
            System.out.println("Second Thread: " + i);
            try {
                Thread.sleep(500);
            }catch (Exception e) {}
        }
    }
}
