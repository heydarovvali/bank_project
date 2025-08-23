package generic_class;

public class Container<T> {

    private T value;

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public static void main(String[] args) {
        Container<String> stringContainer = new Container<>();
        stringContainer.setValue("Hello");
        System.out.println(stringContainer.getValue());

        Container<Integer> intContainer = new Container<>();
        intContainer.setValue(123);
        System.out.println(intContainer.getValue());
    }
}
