package multithread_example;

public class Main {
    public static void main(String[] args) {
        MusicPlayer mp = new MusicPlayer();
        Writer writer = new Writer();

        mp.start();      // Musiqi səslənməyə başlayır
        writer.start();  // Yazı yazılır
    }
}
