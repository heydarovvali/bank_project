package equals_hashCode_example;

import java.util.Objects;

public class TestClassOvrd {
    private int a, b;

    public TestClassOvrd(int a, int b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof TestClassOvrd)) {
            return false;
        }
        TestClassOvrd c = (TestClassOvrd) o;

        return Integer.compare(a, c.a) == 0 && Integer.compare(b, c.b) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(a, b);
    }
}
