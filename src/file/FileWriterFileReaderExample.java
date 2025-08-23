package file;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileWriterFileReaderExample {
    public static void main(String[] args) {
        String filename = "example.txt";

        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("Hello, Java File Handling!");
            System.out.println("File written successfully");
        } catch (IOException e) {
            e.printStackTrace();
        }


        try(FileReader reader = new FileReader(filename)) {
            int character;
            while((character = reader.read()) != -1){
                System.out.println((char)character);
            }
        }catch(IOException e){
            e.printStackTrace();
        }

    }
}
