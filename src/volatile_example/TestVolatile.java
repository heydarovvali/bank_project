package volatile_example;

public class TestVolatile {   // Yəni bir thread dəyişəni dəyişəndə, digərləri də həmin dəyişikliyi dərhal görsün deyə volatile istifadə olunur.Meqsed budur.
    volatile boolean on = true;
    public void run(){
        new Thread(()->{
            while(on){

            }
            System.out.println("Thread dayandi");
        }).start();
    }
    public void stop(){
        on = false;
    }

    public static void main(String[] args) throws InterruptedException  {
        TestVolatile t = new TestVolatile();
        t.run();
        Thread.sleep(2000);
        t.stop();
    }
}
