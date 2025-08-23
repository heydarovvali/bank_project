package file;

import java.io.*;

public class BufferedFileExample {
    public static void main(String[] args) {
        String filename = "buffered_example.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("BufferedWriter Example");
            writer.newLine();
            writer.write("Second line");
            System.out.println("Buffered file written successfully");
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
