package comparablevscomparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        //Comparable -> compareto() methodu
        //Obyektin özündə təbii sıralama qaydasını (natural ordering) təyin edir.
        //compareTo(T o) metodunu override edirsən.
        //Bir sinif yalnız 1 Comparable implement edə bilər (çünki yalnız 1 natural order ola bilər)

        List<Duck> ducks = new ArrayList<>();
        ducks.add(new Duck("Donald",12));
        ducks.add(new Duck("Trump",14));
        Collections.sort(ducks);
        System.out.println(ducks);
        Collections.reverse(ducks);
        System.out.println(ducks);
    }
}
