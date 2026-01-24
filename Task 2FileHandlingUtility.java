import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileHandlingUtility {

    public static void main(String[] args) {
        try {
            // Create a file
            File file = new File("sample.txt");
            if (file.createNewFile()) {
                System.out.println("File created: " + file.getName());
            } else {
                System.out.println("File already exists.");
            }

            // Write to the file
            FileWriter writer = new FileWriter(file);
            writer.write("Hello, this is File Handling in Java.");
            writer.close();
            System.out.println("Successfully wrote to the file.");

            // Read the file
            Scanner reader = new Scanner(file);
            System.out.println("Reading from file:");
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }
            reader.close();

        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
}
