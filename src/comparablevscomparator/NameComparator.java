package comparablevscomparator;

import java.util.Comparator;

public class NameComparator implements Comparator<Duck> {
    //Comparator 2 parametr alir methodun icine
    //Burda Comparatorla adlarina gore siralama edirik
    @Override
    public int compare(Duck d1, Duck d2) {
        return d1.getName().compareTo(d2.getName());
    }
}
