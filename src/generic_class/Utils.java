package generic_class;

public class Utils {

    public static <T> void print(T data){ // generic metod
        System.out.println("Melumat: " + data);
    }

    public static void main(String[] args) {
        Utils.print("Salam");
        Utils.print(123);
        Utils.print(12.4);
    }
}
