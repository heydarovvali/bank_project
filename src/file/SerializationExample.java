package file;

import java.io.*;

public class SerializationExample {
    public static void main(String[] args) {
        String filename = "person.ser";

        try(ObjectOutputStream out  = new ObjectOutputStream(new FileOutputStream(filename))){
            Person person = new Person("Ali", 25);
            out.writeObject(person);
            System.out.println("Object serialized successfully.");
        }
        catch(IOException e){
            e.printStackTrace();
        }

        try(ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))){
            Person deserializedPerson = (Person) in.readObject();
            System.out.println("Object deserialized successfully.");
            deserializedPerson.display();
        }
        catch (IOException | ClassNotFoundException e){
            e.printStackTrace();
        }
    }
}
