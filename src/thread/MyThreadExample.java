package thread;

public class MyThreadExample extends Thread {
    @Override
    public void run() {
        System.out.println("Bu thread isleyir: " + Thread.currentThread().getName());
    }
}

