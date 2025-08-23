package lamda_expression;

public class LamdaRunnableSample {
//    public static void main(String[] args) {           // bu lamdasiz numunedir yeni enenevi usul
//        Runnable r = new Runnable() {
//
//            @Override
//            public void run() {
//                System.out.println("Thread calisir");
//            }
//        };
//        Thread t = new Thread(r);
//        t.start();
//    }

    public static void main(String[] args) {   // Lambda expression ilə bunu qısaldıb belə yaza bilərik
        Runnable rn = () -> System.out.println("Thread calisir....");
        Thread t1 = new Thread(rn);
        t1.start();
    }
}
