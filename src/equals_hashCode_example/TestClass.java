package equals_hashCode_example;

import java.util.Objects;

public class TestClass {
    private int a,b;
    public TestClass(int a, int b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TestClass testClass = (TestClass) o;
        return a == testClass.a && b == testClass.b;
    }

//    @Override
//    public int hashCode() {
//        return Objects.hash(a, b);
//    }
}
