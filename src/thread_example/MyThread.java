package thread_example;

public class MyThread extends Thread {
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("MyThread işləyir: " + i);
        }
    }

    public static void main(String[] args) {
        MyThread thread = new MyThread();
        thread.start();  // thread başlatmaq üçün start() istifadə olunur
        for (int i = 0; i < 5; i++) {
            System.out.println("Main thread işləyir: " + i);
        }
    }
}
