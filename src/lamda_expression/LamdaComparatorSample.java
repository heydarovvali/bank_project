package lamda_expression;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class LamdaComparatorSample {
//    public static void main(String[] args) {   // Ənənəvi üsulda obyektləri müqayisə etmək üçün Comparator istifadə edirdik
//        List<String> names = Arrays.asList("Elvin", "Aysel", "Murad", "Zəhra");
//        Collections.sort(names, new Comparator<String>() {
//            @Override
//            public int compare(String s1, String s2) {
//                return s1.compareTo(s2);
//            }
//        });
//        System.out.println(names);
//    }


    public static void main(String[] args) {   // Lambda ilə qısaldılmış variant:
        List<String> names = Arrays.asList("Elvin", "Aysel", "Murad", "Zəhra");
        names.sort((s1, s2) -> s1.compareTo(s2));
        System.out.println(names);
    }
}
