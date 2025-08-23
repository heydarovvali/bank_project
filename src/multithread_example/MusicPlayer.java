package multithread_example;

public class MusicPlayer extends Thread {
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Musiqi səslənir...");
        }
    }
}
class Writer extends Thread {
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Yazı yazılır...");
        }
    }
}
