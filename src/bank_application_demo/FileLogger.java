package bank_application_demo;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class FileLogger {
    private final static String LOG_FILE = "transactions.log";
    public static void log(String message) {
        try(FileWriter writer = new FileWriter(LOG_FILE, true)){
            writer.write((LocalDateTime.now() + " - " + message + "\n"));
        }catch (IOException e){
            System.out.println("Error writing to log file: " + e.getMessage());
        }
    }
}
