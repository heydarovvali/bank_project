package prototype_pattern;

public class Phone implements Prototype {    //Məqsəd: Yeni obyekt yaratmaq əvəzinə mövcud obyekti klonlamaq (yəni surətini çıxarmaq).
    private String name;                     //Harada istifadə olunur:
    private String brand;                    //Çox bahalı obyekt yaratmaq istəyəndə (məs: böyük konfiqurasiyalar, kompleks obyektlər).
    private double price;                    //Mövcud obyektin eyni xüsusiyyətlərlə kopyasını tez almaq lazım gələndə.
                                             //Faydası: Performance qazanılır, çünki new ilə sıfırdan yaratmaq əvəzinə hazır obyekti kopyalayırıq.
    public Phone(String name, String brand, double price) {
        this.name = name;
        this.brand = brand;
        this.price = price;
    }

    @Override
    public Prototype clone() {   // yeni obyekt eyni dəyərlərlə yaradılır
        return new Phone(name, brand, price);
    }

    public void showInfo() {
        System.out.println("Name: " + name + ", Brand: " + brand + ", Price: " + price);
    }
}
