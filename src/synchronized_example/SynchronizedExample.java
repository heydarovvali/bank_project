package synchronized_example;

public class SynchronizedExample {
    private int counter = 0;

    // synchronized metodu – bu metoda eyni anda yalnız bir thread daxil ola bilər
    public synchronized void increment() {
        counter++;
    }

    public static void main(String[] args) throws InterruptedException {
        SynchronizedExample example = new SynchronizedExample();

        //thread-1

        Thread t1 = new Thread(() ->{
            for (int i = 0; i < 1000; i++) {
                example.increment();
            }
        });

        //thread-2
        Thread t2 = new Thread(() ->{
            for (int i = 0; i < 1000; i++) {
                example.increment();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();
        System.out.println("Nəticə: " + example.counter);
    }
}
