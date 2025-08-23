package optional_example;

import java.util.Optional;

public class OptionalExample {
    public static Optional<String> getName(boolean flag) {
        if (flag) {
            return Optional.of("John");
        }else {
            return Optional.empty();  // deyer yoxdur
        }
    }

    public static void main(String[] args) {
        Optional<String> nameOpt1  = getName(true);
        Optional<String> nameOpt2  = getName(false);

        // Əgər dəyər varsa çap et, yoxdursa "Ad yoxdur" yaz
        System.out.println(nameOpt1.orElse("Ad yoxdur")); //John
        System.out.println(nameOpt2.orElse("Ad yoxdur")); // Ad yoxdur

        // Null yoxlama əvəzinə

        nameOpt1.ifPresent(name -> System.out.println("Ad: " + name));  //Ad: John
        nameOpt2.ifPresent(name -> System.out.println("Ad: " + name)); // çap olunmayacaq
    }
}
