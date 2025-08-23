package singleton_pattern;

public class Singleton {
    private static Singleton instance;   // sinifin yeganə obyekti üçün dəyişən

    private Singleton() {   // private constructor
        System.out.println("Singleton yaradıldı!");
    }
    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();  // obyekt ilk dəfə yaradılır
        }
        return instance;   // sonra həmişə eyni obyekt qaytarılır
    }
    public void showMessage() {
        System.out.println("Salam, mən Singletonam!");
    }
}
