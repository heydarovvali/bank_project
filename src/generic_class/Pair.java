package generic_class;

public class Pair<K, V> {
    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }

    public static void main(String[] args) {
        Pair<String, Integer> student = new Pair<String, Integer>("Orxan", 90);
        System.out.println(student.getKey() + " - " + student.getValue());
    }
}
