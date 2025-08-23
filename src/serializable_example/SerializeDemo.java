package serializable_example;

import java.io.*;

public class SerializeDemo {
    public static void main(String[] args) {
        Student student = new Student("Ali",20);

        // Serialize: obyekti fayla yazırıq
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("student.ser"))) {
            oos.writeObject(student);
            System.out.println("Obyekt serialize edildi.");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Deserialize: fayldan obyekti oxuyuruq
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream("student.ser"))) {
            Student deserializedStudent = (Student) ois.readObject();
            System.out.println("Deserialize edilmiş obyekt: " + deserializedStudent);
        }catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
