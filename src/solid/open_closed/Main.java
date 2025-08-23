package solid.open_closed;

public class Main {      //Bu prinsipə görə bir sinif dəyişikliklər üçün qapalı, genişləndirmək üçün açıq olmalıdır. Yəni mövcud kodu dəyişmədən, yeni funksiyalar əlavə edə bilməliyik.
    public static void main(String[] args) {
        AreaCalculator calculator = new AreaCalculator();
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(5, 10);

        System.out.println("Circle Area: " + calculator.calculateArea(circle));
        System.out.println("Rectangle Area: " + calculator.calculateArea(rectangle));
    }
}
