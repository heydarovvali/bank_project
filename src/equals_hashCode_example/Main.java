package equals_hashCode_example;

public class Main {
    public static void main(String[] args) {
//        TestClass a1 = new TestClass(1, 2);
//        TestClass a2 = new TestClass(1, 2);
//
//        System.out.println(a1.equals(a2));
//        System.out.println(a1 == a2);


        TestClassOvrd test1 = new TestClassOvrd(10,11);
        TestClassOvrd test2 = new TestClassOvrd(10,11);

        if (test1.equals(test2)) {
            System.out.println("Beraberik");
        }else {
            System.out.println("Beraber deyilik");
        }
        System.out.println(test2.equals(test1));
        System.out.println(test2.equals(null));
    }
}
