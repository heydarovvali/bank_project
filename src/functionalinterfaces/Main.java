package functionalinterfaces;

import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        //FUnctional interface ler icinde sadece 1 abstract method tutan interface lerdir 1 den cox abstract method ola bilmez

        //Consumer -> void dir 1 parametr qebul eliyir geriye deyer qaytarmir
        Consumer<String> consumer = s -> System.out.println(s);
        consumer.accept("Hello");


        //Predicate -> boolean qaytarir true false oldugunu yoxluyur 1 parametr var
        //meselen burda yoxluyuramki s-in ici bosdursa true bos deilse false verir
        Predicate<String> predicate = s ->s.isEmpty();
        boolean test = predicate.test("   ");
        System.out.println(test);


        //Supplier -> <T> get methodu var ve parametri olmur
        //burda hecne yoxdu sadece yeni arraylist yaradib sora get edirik elde edirik
        Supplier<ArrayList> supplier = () -> new ArrayList();
        ArrayList arrayList = supplier.get();


        //Function -> <T> 1 parametr i var
        //burda meselen string verirsen olcusunu tapir integer olaraq gosterir
        Function<String,Integer> function = s-> s.length();
        Integer hello = function.apply("Hello");
        System.out.println(hello);

    }
}
