package thread;

public class ThreadExample1 {
    public static void main(String[] args) {
        MyThreadExample myThreadExample = new MyThreadExample();  // Thread obyekti yaradilir
        myThreadExample.start(); // Thread işə düşür → run() avtomatik çağırılır
    }
}
