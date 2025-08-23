package thread2;

public class MyThread extends Thread {
    @Override
    public void run() {
        for (int i = 0; i <=5; i++) {
            System.out.println("Thread isleyir: " + i);
            try{
                Thread.sleep(1000); // 1 saniye gozleyir
            }catch(InterruptedException e){
                System.out.println("Thread dayandilirdi");
            }
        }
    }
}
