package comparablevscomparator;

import java.util.Comparator;

public class AgeComparator implements Comparator<Duck> {
    //Burda Comparatorla cekiye gore siralama edir
    @Override
    public int compare(Duck d1, Duck d2) {
        return d1.getWeight()- d2.getWeight();
    }
}
