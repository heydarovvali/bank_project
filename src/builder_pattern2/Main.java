package builder_pattern2;

public class Main {
    public static void main(String[] args) {
        Student st = new Student.StudentBuilder("Vali","Heydarov","Aku",29)
                .setHighNote(52)
                .setLowNote(22)
                .build();
    }
}
