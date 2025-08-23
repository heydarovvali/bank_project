package builder_pattern2;

public class Student {
    private String name;
    private String surname;
    private String schoolName;
    private int age;
    private int highNote;
    private int lowNote;

    private Student(StudentBuilder sb) {
        this.name = sb.name;
        this.surname = sb.surname;
        this.schoolName = sb.schoolName;
        this.age = sb.age;
        this.highNote = sb.highNote;
        this.lowNote = sb.lowNote;
    }

    public static class StudentBuilder {
        private String name;
        private String surname;
        private String schoolName;
        private int age;
        private int highNote;
        private int lowNote;

        public StudentBuilder(String name, String surname, String schoolName, int age) {
            this.name = name;
            this.surname = surname;
            this.schoolName = schoolName;
            this.age = age;
        }

        public StudentBuilder setHighNote(int highNote) {
            this.highNote = highNote;
            return this;
        }

        public StudentBuilder setLowNote(int lowNote) {
            this.lowNote = lowNote;
            return this;
        }

        public Student build() {
            return new Student(this);
        }
    }
}
